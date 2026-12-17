package org.example.AgenticRAG;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.store.embedding.EmbeddingSearchRequest;

public class KnowledgeSearchTool {

	private final KnowledgeBase knowledgebase;
	
	public KnowledgeSearchTool(KnowledgeBase knowledgebase) {
		this.knowledgebase=knowledgebase;
	}
	
	  @Tool("""
	            Search the educational knowledge base
	            for course policies, refunds, certificates,
	            course access and technical support information.

	            Use this tool when organization-specific
	            information is required.
	            """)
	  
	  public String SearchQuery(@P("A focused sematic search") String Query) {
		  var queryembed=knowledgebase.getEmbeddingModel()
		  .embed(Query)
		  .content();
		  
		  EmbeddingSearchRequest searchRequest = EmbeddingSearchRequest.builder()
				                                 .queryEmbedding(queryembed)
				                                 .maxResults(3)
				                                 .minScore(0.5)
				                                 .build();
		  var SearchResult = knowledgebase.getEmbeddingStore().search(searchRequest);
		  if (SearchResult.matches().isEmpty()) {

	            return """
	                    No relevant information was found
	                    in the knowledge base.
	                    """;
	        }
		  StringBuilder context = new StringBuilder();
		  for (var match : SearchResult.matches()) {

	            TextSegment segment = match.embedded();

	            context.append("Similarity score: ")

	                    .append(match.score())

	                    .append("\n")

	                    .append(segment.text())

	                    .append("\n\n")
	                    .append(segment.metadata());
	            System.out.println("[RAG TOOL] Retrieved score: " + match.score());
	        }
	        return context.toString();
	  }
}
	

		  
	  

