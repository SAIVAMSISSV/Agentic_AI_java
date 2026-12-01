package org.example.rag_dynamic_app.Services;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingSearchRequest;
import dev.langchain4j.store.embedding.EmbeddingStore;

@Service
public class HybridSearch {
	
	private JdbcTemplate jdbc;
	private EmbeddingModel embeddingmodel;
	private EmbeddingStore<TextSegment> embeddingStore;
	
	
	public HybridSearch(JdbcTemplate jdbc,EmbeddingModel embeddingmodel,EmbeddingStore<TextSegment> embeddingStore) {
		this.jdbc=jdbc;
		this.embeddingmodel=embeddingmodel;
		this.embeddingStore=embeddingStore;
	}
	
	  public record SearchHit(
	            String text,
	            String source,
	            String documentId,
	            double score
	    ) {}
	    
	    private record RankedHit(
	            SearchHit hit,
	            double rrfScore
	    ) {}
	    
	    public List<SearchHit> search(String Question){
	    	if(Question.isEmpty()) {
	    		throw new IllegalArgumentException("Input is empty");
	    	}
	    	
	    	List<SearchHit> KeyResult=KeywordSearch(Question);
	    	List<SearchHit> VectorResult = VectorSearch(Question);
	        System.out.println("Resullts are"+KeyResult+"  "+VectorResult);
	        Map<String, RankedHit> merged = new HashMap<>();
	        addRrfScores(merged, KeyResult);
	        addRrfScores(merged, VectorResult);
	        return merged.values()
	        		.stream()
	        		.sorted(
	        				 Comparator.comparingDouble(
	                                 RankedHit::rrfScore
	                         ).reversed()

	        				)
	        		.limit(5)
	                .map(item -> new SearchHit(

	                        item.hit().text(),

	                        item.hit().source(),

	                        item.hit().documentId(),

	                        item.rrfScore()
	                ))

	                // Convert the stream to a List.
	                .toList();
	        
	    	
	    	
	    }
	    
	    public List<SearchHit> KeywordSearch(String Question){
	    	String sql = """
		            SELECT c.chunk_text,
		                   d.filename,
		                   c.document_id,
		                   ts_rank(
		                       to_tsvector('english', c.chunk_text),
		                       plainto_tsquery('english', ?)
		                   ) AS rank_score
		            FROM rag_document_chunks c
		            JOIN rag_documents d
		              ON d.document_id = c.document_id
		            WHERE d.status = 'READY'
		              AND to_tsvector('english', c.chunk_text)
		                  @@ plainto_tsquery('english', ?)
		            ORDER BY rank_score DESC
		            LIMIT 10
		            """;

		        return jdbc.query(
		                sql,
		                (rs, rowNum) -> new SearchHit(
		                        rs.getString("chunk_text"),
		                        rs.getString("filename"),
		                        rs.getString("document_id"),
		                        rs.getDouble("rank_score")
		                ),
		                Question,
		                Question
		        );
	    	
			
	    	
	    }
	    
	    public List<SearchHit> VectorSearch(String Question){
	    	var embedding = embeddingmodel.embed(Question).content();

	        var request = EmbeddingSearchRequest.builder()
	                .queryEmbedding(embedding)
	                .maxResults(10)
	                .minScore(0.5)
	                .build();
	        
	        return embeddingStore.search(request)
	                .matches()
	                .stream()
	                .map(match -> new SearchHit(
	                        match.embedded().text(),
	                        match.embedded().metadata()
	                                .getString("source"),
	                        match.embedded().metadata()
	                                .getString("documentId"),
	                        match.score()
	                ))
	                .toList();
	    }
	  
	    private void addRrfScores(Map<String, RankedHit> merged, List<SearchHit> keywordResults) 
		{
		      int k = 60;
		      for (int i = 0; i < keywordResults.size(); i++) {

		            SearchHit hit = keywordResults.get(i);

		            // Identify a chunk by document and content.
		            String key = hit.documentId() + "\u0000" + hit.text();

		            // Rank starts at 1, not 0.
		            int rank = i + 1;

		            // RRF formula: 1 / (k + rank)
		            double contribution = 1.0 / (k + rank);

		            RankedHit previous = merged.get(key);

		            double total = contribution;

		            if (previous != null) {
		                total += previous.rrfScore();
		            }

		            merged.put(key, new RankedHit(hit, total));
		        }
			
		}
	

}
