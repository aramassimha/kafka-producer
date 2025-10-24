package com.samarait.server;

import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

@Service
public class KafkaMessagePublisher {
	
	@Autowired
	private KafkaTemplate<String, Object> template;
	
	public void sendMessageToTopic(String message) {
		CompletableFuture<SendResult<String, Object>> future = template.send("samara-tech1", message);
		
		future.whenComplete((result, ex) ->{
			if(ex == null) {
				System.out.println("message is delivered successfully");
				System.out.println(result.getRecordMetadata().topic() + "topic");
				System.out.println(result.getRecordMetadata().partition() + "partitions");
				System.out.println(result.getRecordMetadata().offset() + "offset");
			}
		});
	}
	

}
