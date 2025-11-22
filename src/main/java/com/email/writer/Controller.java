package com.email.writer;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/email")
@AllArgsConstructor
public class Controller {

    private final Service service;

    public Controller(Service service) {
        this.service = service;
    }
    @PostMapping("/generate")
    public ResponseEntity<String> generateEmail(@RequestBody Request request){
       String response =  service.generateEmailReply(request);
        return ResponseEntity.ok(response);
    }
}
