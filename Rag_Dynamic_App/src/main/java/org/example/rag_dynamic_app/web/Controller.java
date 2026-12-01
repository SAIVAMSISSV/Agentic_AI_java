package org.example.rag_dynamic_app.web;

import java.io.IOException;
import java.util.List;

import org.example.rag_dynamic_app.Services.AgenticRagAssistant;
import org.example.rag_dynamic_app.Services.DocumentService;
import org.example.rag_dynamic_app.Services.DocumentService.UploadResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("Rag")
public class Controller {
	private final DocumentService service;
	private final AgenticRagAssistant agenticRagAssistant;
	
	Controller(DocumentService service,AgenticRagAssistant agenticRagAssistant){
		this.service=service;
		this.agenticRagAssistant=agenticRagAssistant;
	}
	@PostMapping(value="/upload", consumes = "multipart/form-data")
	public  UploadResponse upload(MultipartFile file) throws IOException {
		
		return service.Upload(file);
	}
	
	@GetMapping("/list")
	public List<DocumentService.DocumentInfo>list() {
		
		return service.listDocuments();
	}
	
	 @GetMapping("/search")
	 public List<DocumentService.SearchResult> search(@RequestParam("question")String question){
	 
	    return service.search(question);
	 }
	 
	 
	    public record AskRequest(String question){}

	    
    @PostMapping("/ask")
	public DocumentService.AskResponse ask(@RequestBody AskRequest request){

	    return service.ask(request.question());
	 }
	 
	@PutMapping(
	            value = "/replace",
	            consumes = "multipart/form-data"
	    )
	public DocumentService.UploadResponse replace(
			@RequestParam String id, @RequestParam("file")MultipartFile file) throws IOException
	    {
	    	return service.replace(id, file);
	    }
	
	public record AgenticAnswer(String answer) {}
	    @PostMapping("/agentic-ask")
	public AgenticAnswer agenticAsk(
	            @RequestBody AskRequest request) {

	        if (request == null
	                || request.question() == null
	                || request.question().isBlank()) {

	            throw new IllegalArgumentException(
	                    "Question is required");
	        }

	        String answer =
	                agenticRagAssistant.takeAction(request.question());

	        return new AgenticAnswer(answer);
	    }
	    

}
