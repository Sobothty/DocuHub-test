package com.testing.min_io.service.implement;

import com.testing.min_io.domain.Email;
import com.testing.min_io.domain.User;
import com.testing.min_io.dto.email.EmailRequest;
import com.testing.min_io.repository.MailRepository;
import com.testing.min_io.repository.UserRepository;
import com.testing.min_io.service.AlertTelegramService;
import com.testing.min_io.service.MailService;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class MailServiceImpl implements MailService {

    private final MailRepository mailRepository;
    private final JavaMailSender javaMailSender;
    private final AlertTelegramService alertTelegramService;
    private final UserRepository userRepository;

    @Override
    public String sendEmail(EmailRequest emailRequest) {
        Email email = new Email();
        email.setUuid(UUID.randomUUID().toString());
        email.setFromName(emailRequest.fromName());
        email.setFromEmail(emailRequest.fromEmail());
        email.setToEmail(emailRequest.toEmail());
        email.setContent(emailRequest.content());
        email.setCreatedDate(LocalDate.now());
        email.setSubject(emailRequest.subject());
        email.setContent(emailRequest.content());


        try {

            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");

            helper.setFrom(emailRequest.fromEmail(), emailRequest.fromName());
            helper.setTo(emailRequest.toEmail());
            helper.setSubject(emailRequest.subject());
            helper.setText(emailRequest.content(), true);

            javaMailSender.send(mimeMessage);

            email.setSentDate(LocalDate.now());

            String telegramMessage = """
                    📢 *New Notification*
                    ━━━━━━━━━━━━━━━━━━
                    *📌 Subject:* %s
                    *✉️ From:* %s
                    
                    💬 *Message:* %s
                    
                    ━━━━━━━━━━━━━━━━━━
                    _✅ This is an automated notification from your application._
                    """.formatted(emailRequest.subject(), emailRequest.fromName(), emailRequest.content());

            mailRepository.save(email);


            userRepository.findByEmailAndTelegramIdIsNotNull(emailRequest.toEmail())
                    .ifPresent(userLinkedBotOpt -> alertTelegramService.sendAlert(userLinkedBotOpt.getPhoneNumber(), telegramMessage))
            ;

            return "Email is send successfully";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
