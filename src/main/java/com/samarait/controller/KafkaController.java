package com.samarait.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.samarait.server.KafkaMessagePublisher;

@RestController
@RequestMapping("/producer-app")
public class KafkaController {
	
	@Autowired
	private KafkaMessagePublisher kafkaMessagePublisher;
	
	@GetMapping("/publish/{message}")
	public ResponseEntity<?> sendMessage(@PathVariable String message) {
		
		try {
			for(int i = 0; i <= 10000; i++) {
				kafkaMessagePublisher.sendMessageToTopic(message + " : " + i);
			}
		    
		   return  ResponseEntity.ok("message sent successfully...");
		}
		catch(Exception ex){
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
		
		
	}

}
