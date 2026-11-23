package com.example.RAG_L4j.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.RAG_L4j.Services.RAGService;

@RestController
@RequestMapping("/api-RAG")
public class RAGController {
	
	    private RAGService service;

	    public RAGController(RAGService service)
	    {
	        this.service = service;
	    }

	    @GetMapping("/ask")
	    public String ask(@RequestParam String question)
	    {
	        return service.Ask(question);
	    
	    }
	       

}
