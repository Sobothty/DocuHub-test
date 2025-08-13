package com.testing.min_io.dto.email;

import jakarta.validation.constraints.Email;

import java.util.List;


public record EmailResponse(

        @Email
        String from,
        String fromName,
        String subject,
        List<@Email(message = "Invalid recipient email format") String> recipients,
        String content,
        String template
) {
}
