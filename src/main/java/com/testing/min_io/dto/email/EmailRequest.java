package com.testing.min_io.dto.email;


public record EmailRequest(
        String fromEmail,
        String fromName,
        String toEmail,
        String template,
        String content,
        String subject
) {
}
