package com.svich.testProject.EmailSender.impl;

import com.svich.testProject.EmailSender.EmailSenderService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@Service
public class EmailSenderServiceImpl implements EmailSenderService {
    private final JavaMailSender mailSender;
    private final SimpleMailMessage templateMessage;
    private final TemplateEngine templateEngine;
    private final String baseUrl;

    public EmailSenderServiceImpl(JavaMailSender mailSender,
                                  SimpleMailMessage templateMessage,
                                  TemplateEngine templateEngine,
                                  @Value("${app.base-url}") String baseUrl) {
        this.mailSender = mailSender;
        this.templateMessage = templateMessage;
        this.templateEngine = templateEngine;
        this.baseUrl = baseUrl;
    }

    @Override
    public void sendInvitation(String email, String token, String groupName){
        Context context = new Context();
        context.setVariable("groupName", groupName);
        context.setVariable("invitationUrl", baseUrl + "/invite/" + token);
        String html = templateEngine.process("email/invitation", context);

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, "UTF-8");
            helper.setFrom(templateMessage.getFrom());
            helper.setSubject(templateMessage.getSubject());
            helper.setTo(email);
            helper.setText(html, true);
            mailSender.send(message);
        }
        catch (MailException | MessagingException ex) {
            // simply log it and go on...
            System.err.println(ex.getMessage());
        }
    }

}
