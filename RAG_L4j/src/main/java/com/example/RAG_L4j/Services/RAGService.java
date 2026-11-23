package com.example.RAG_L4j.Services;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Service;

import com.example.RAG_L4j.Assistant.Assistant;
import com.example.RAG_L4j.config.*;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import jakarta.annotation.PostConstruct;

@Service
public class RAGService {
	
	private final EmbeddingStoreIngestor ingestor;
	private final Assistant assistant;
	
	public RAGService(EmbeddingStoreIngestor ingestor,Assistant assistant) {
		this.ingestor=ingestor;
		this.assistant=assistant;
	}
  
	@PostConstruct
	public void SeedKnowdgeBase() throws IOException {
		
		var resolver = new PathMatchingResourcePatternResolver();
		
		Resource[] files =
                resolver.getResources("classpath:docs/*.txt");
		int count=0;
		for(Resource file:files) {
			String text = new String(file.getInputStream().readAllBytes(),StandardCharsets.UTF_8);
			
		Document doc = Document.from(text);
		doc.metadata().put("source",file.getFilename());
		ingestor.ingest(doc);
		count++;	
	}
		   System.out.println(
	                "[RAG] Ingested "
	                        + count
	                        + " document(s) into the vector store."
	        );  
		   
}
	public String Ask(String Question) {
		return assistant.answer(Question);
	}
}
