package org.example.rag_dynamic_app.Services;

import java.util.List;

import org.example.rag_dynamic_app.Services.HybridSearch.SearchHit;
import org.springframework.stereotype.Component;

import dev.langchain4j.agent.tool.Tool;

@Component
public class KnowledgeSearchTool
{
	
    private final HybridSearch hybridSearchService;

    public KnowledgeSearchTool(HybridSearch hybridSearchService)
    {

        this.hybridSearchService = hybridSearchService;
    }
    
    @Tool("""
            Search uploaded knowledge-base documents.
            Use this tool for questions about uploaded
            course content, policies, fees, schedules,
            or other document-specific information.
            """)
    public String searchKnowledgeBase(String question) 
    {
    	List<SearchHit> results = hybridSearchService.search(question);
    	if(results.isEmpty())
    	{
    		return "No relevant documents found";
    	}
    	
    	StringBuilder context = new StringBuilder();
    	
    	for(int i=0; i < results.size(); i++)
    	{
    		var hit=results.get(i);
    	    context.append("Source: ")
            .append(hit.source())
            .append("\nDocument ID: ")
            .append(hit.documentId())
            .append("\nContent: ")
            .append(hit.text())
            .append("\n\n");
    	}
    	return context.toString();
    
    }

}