package poly.edu.vn.asmjava5.service;

import jakarta.mail.MessagingException;

public interface MailService {
    void send(String to, String subject, String body) throws MessagingException;
}