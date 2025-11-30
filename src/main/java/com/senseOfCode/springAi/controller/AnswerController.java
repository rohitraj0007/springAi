package com.senseOfCode.springAi.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.senseOfCode.springAi.entity.MathsSolutionFormat;

// model option sonar,sonar-pro,sonar-reasoning,sonar-reasoning-pro,sonar-deep-search,sonar-deep-search-pro
@RestController
@RequestMapping("/api")
public class AnswerController {
	
	
	private ChatClient chatClient;
	
	@Autowired
	private OpenAiChatModel chatModel;
	
	public AnswerController(OpenAiChatModel chatModel) {
		this.chatClient = ChatClient.create(chatModel);
	}
	/*
	 * public AnswerController(ChatClient.Builder chatClientBuilder) {
	 * this.chatClient = chatClientBuilder.build(); }
	 */

	@GetMapping("/model/{model}/{question}")
	public String getAnswer(@PathVariable String model,
            @PathVariable String question) {
		System.out.println("model used is :"+model);
		System.out.println("question asked :"+question);
		ChatResponse response = chatModel.call(
			    new Prompt(
			        "i am adding one question with multiple answer please provide the best answer. the question is :"+question,
			        OpenAiChatOptions.builder()
			            .model(model)
			            .temperature(0.4)
			        .build()
			    ));
		return response.getResult().getOutput().getText();
	}
	
	@GetMapping("/client/{model}/{question}")
	public ChatClientResponse getAnswerByClient(@PathVariable String model,
            @PathVariable String question) {
		System.out.println("model used is :"+model);
		System.out.println("question asked :"+question);
		return chatClient.prompt(new Prompt(
		        "i am adding one question with multiple answer please provide the best answer. the question is :"+question,
		        OpenAiChatOptions.builder()
		            .model(model)
		            .temperature(0.4)
		        .build()
		    )).call().chatClientResponse();
			       
	}
	
	@GetMapping("/client/math/{model}/{question}")
	public MathsSolutionFormat getMathsAnswerByClient(@PathVariable String model,
            @PathVariable String question) {
		System.out.println("model used is :"+model);
		System.out.println("question asked :"+question);
		return chatClient.prompt(new Prompt(
		        question,
		        OpenAiChatOptions.builder()
		            .model(model)
		            .temperature(0.4)
		        .build()
		    )).call().entity(MathsSolutionFormat.class);
			       
	}

}
