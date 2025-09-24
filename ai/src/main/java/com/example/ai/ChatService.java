package com.example.ai;

import java.util.Collections;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.StreamingChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.ai.playload.CricketResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import reactor.core.publisher.Flux;

@Service
public class ChatService {

    @Autowired
    private ChatModel chatModel;

    @Autowired
    private StreamingChatModel streamingChatModel;

    // ----------------------Text Generate--------------
    public String generateResponse(String inputText) {
        // you are ai
        String response = chatModel.call(inputText);
        return response;
    }

    public Flux<String> streamResponse(String inputText) {
        // you are ai
        Flux<String> response = chatModel.stream(inputText);
        return response;
    }

    // --------------------Cricket Bot---------------

    public CricketResponse generateCricketResponse(String inputText) throws JsonProcessingException {
        String promptString = "You are a cricket expert. Answer the question: \"" + inputText + "\". " +
                "If the question is unrelated to cricket, respond with a joke saying it’s out of context. " +
                "Only return JSON like this (without any code block): { \"content\": \"your answer here\" }.";

        ChatResponse cricketResponse = chatModel.call(new Prompt(promptString));

        String responseString = cricketResponse.getResult().getOutput().getText().trim();

        // Remove Markdown code block wrappers if present
        if (responseString.startsWith("```")) {
            responseString = responseString.replaceAll("(?s)```(?:json)?\\s*", "") // remove opening ```
                    .replaceAll("```", "") // remove closing ```
                    .trim();
        }

        // Optionally print for debugging
        System.out.println("Cleaned response: " + responseString);

        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(responseString, CricketResponse.class);
    }

    // ---------Image Bot----------------

    // private String apiKey = "AIzaSyAmzOpN5qaHZa5vs-WUr7VY2iserwx2exI";

    // private final String API_URL =
    // "https://generativelanguage.googleapis.com/v1beta/openai/images/generations/model/imagen-3.0-generate-002";

    // public byte[] generateImageFromText(String prompt) {
    // RestTemplate restTemplate = new RestTemplate();

    // String url = API_URL + apiKey;

    // String requestBody = "{ \"contents\": [{ \"parts\": [{ \"text\": \"" + prompt
    // + "\" }] }] }";

    // HttpHeaders headers = new HttpHeaders();
    // headers.setContentType(MediaType.APPLICATION_JSON);
    // headers.setAccept(Collections.singletonList(MediaType.APPLICATION_OCTET_STREAM));

    // HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

    // ResponseEntity<byte[]> response = restTemplate.exchange(url, HttpMethod.POST,
    // entity, byte[].class);

    // if (response.getStatusCode() == HttpStatus.OK) {
    // return response.getBody();
    // } else {
    // throw new RuntimeException("Failed to generate image: " +
    // response.getStatusCode());
    // }
    // }
}
