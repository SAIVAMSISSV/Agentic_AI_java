package org.example.rag_dynamic_app.config;

import org.example.rag_dynamic_app.Services.AgenticRagAssistant;
import org.example.rag_dynamic_app.Services.KnowledgeAssistant;
import org.example.rag_dynamic_app.Services.KnowledgeSearchTool;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiEmbeddingModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.pgvector.PgVectorEmbeddingStore;

@Configuration
public class Rag_Config {
	
	
	@Bean
	ChatModel chatModel(@Value("${openai.api.key}") String Apikey,
            @Value("${openai.model}") String model){
		return OpenAiChatModel.builder()
				.apiKey(Apikey)
				.modelName(model)
				.build();
	}
    @Bean
	EmbeddingModel embeddingModel(@Value("${openai.api.key}")String ApiKey,@Value("${openai.embedding.model}")String model) {
		
		return OpenAiEmbeddingModel.builder()
				.apiKey(ApiKey)
				.modelName(model)
				.build();
	}
	
	@Bean
	KnowledgeAssistant Assistant(ChatModel chatModel) {
		   return AiServices.builder(KnowledgeAssistant.class)
				   .chatModel(chatModel)
				   .build();
		}
	@Bean
	AgenticRagAssistant agenticRagAssistant(ChatModel chatModel,KnowledgeSearchTool tool) {
		   return AiServices.builder(AgenticRagAssistant.class)
				   .chatModel(chatModel)
				   .tools(tool)
				   .build();
		}
	@Bean
	EmbeddingStore<TextSegment> embeddingStore( @Value("${rag.pgvector.host}") String host,
            @Value("${rag.pgvector.port}") int port,
            @Value("${rag.pgvector.database}") String database,
            @Value("${rag.pgvector.user}") String user,
            @Value("${rag.pgvector.password}") String password,
            @Value("${rag.pgvector.table}") String table,
            @Value("${rag.pgvector.dimension}") int dimension){
		
		return PgVectorEmbeddingStore.builder()
				.host(host)
				.port(port)
				.database(database)
				.user(user)
				.password(password)
				.table(table)
				.dimension(dimension)
				.createTable(true)
				.build();
		
	}
}
