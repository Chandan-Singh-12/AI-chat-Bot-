package com.example.ai;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.ai.playload.CricketResponse;

import reactor.core.publisher.Flux;

@Controller
@RequestMapping("/api/v1/chat")
@CrossOrigin("*")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @GetMapping
    public ResponseEntity<String> generateResponse(
            @RequestParam(value = "inputText", required = true) String inputText) {
        String responseText = chatService.generateResponse(inputText);
        return ResponseEntity.ok(responseText);
    }

    @GetMapping("/stream")
    public Flux<String> streamResponse(
            @RequestParam(value = "inputText") String inputText) {
        Flux<String> response = chatService.streamResponse(inputText);
        return response;
    }

    @GetMapping("/cricket")
    public ResponseEntity<CricketResponse> cricketResponse(
            @RequestParam("inputText") String inputText) throws IOException {

        CricketResponse cricketResponse = chatService.generateCricketResponse(inputText);
        return ResponseEntity.ok(cricketResponse);
    }

    // @GetMapping("/image")
    // public ResponseEntity<byte[]> generateImage(@RequestParam String prompt) {
    // byte[] imageBytes = chatService.generateImageFromText(prompt);

    // HttpHeaders headers = new HttpHeaders();
    // headers.setContentType(MediaType.IMAGE_PNG); // Assuming Gemini returns PNG,
    // change if needed
    // headers.setContentLength(imageBytes.length);

    // return new ResponseEntity<>(imageBytes, headers, HttpStatus.OK);
    // }
}