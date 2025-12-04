package dev.jhon0206.springmail.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import dev.jhon0206.springmail.dto.EmailDto;
import dev.jhon0206.springmail.service.EmailService;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class MailController {

    private final EmailService emailService;

    @PostMapping("/send-mail")
    public String sendMail(@RequestBody EmailDto email) {
        try {
            emailService.sendMail(email);
            return String.format("Email sended to %s", email.to());
        } catch (Exception e) {
            return String.format("Error: %s", e.getMessage());
        }
    }
}