package com.testing.min_io.controller;


import com.testing.min_io.dto.email.EmailRequest;
import com.testing.min_io.service.MailService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/notification")
public class MailController {

    public final MailService mailService;

    @PostMapping
    public ResponseEntity<?> sendMail(@RequestBody EmailRequest emailRequest){

        return new ResponseEntity<>(
                Map.of(
                        "data", mailService.sendEmail(emailRequest),
                        "message", "Send email success"
                ),
                HttpStatus.OK
        );
    }
}
