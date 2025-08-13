package com.testing.min_io.service;

import com.testing.min_io.dto.email.EmailRequest;
import com.testing.min_io.dto.email.EmailResponse;

public interface MailService {
    String sendEmail(EmailRequest emailRequest);
}
