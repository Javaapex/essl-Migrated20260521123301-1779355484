```java
package com.example.project.service;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import com.example.project.model.Log;
import jakarta.mail.MessagingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessage;
import org.springframework.mail.javamail.MimeMessageHelper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmailServiceTest {

    @Mock
    private JavaMailSender mailSender;

    @Mock
    private MimeMessage message;

    @Mock
    private MimeMessageHelper helper;

    @InjectMocks
    private EmailService emailService;

    @BeforeEach
    void setup() {
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(message.createMimeMessageHelper(any(), any())).thenReturn(helper);
    }

    @Test
    void sendHtmlEmail_NoBcc_SendsEmailWithConfiguredFrom() throws MessagingException {
        // Arrange
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";
        when(helper.setTo(to)).thenReturn(helper);
        when(helper.setCc(cc)).thenReturn(helper);
        when(helper.setSubject(subject)).thenReturn(helper);
        when(helper.setText(htmlContent, true)).thenReturn(helper);

        // Act
        emailService.sendHtmlEmail(to, cc, null, subject, htmlContent);

        // Assert
        assertThat(helper.getFrom()).isEqualTo("configured mail username");
    }

    @Test
    void sendHtmlEmail_WithBcc_SendsEmailWithBcc() throws MessagingException {
        // Arrange
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String[] bcc = {"bcc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";
        when(helper.setTo(to)).thenReturn(helper);
        when(helper.setCc(cc)).thenReturn(helper);
        when(helper.setBcc(bcc)).thenReturn(helper);
        when(helper.setSubject(subject)).thenReturn(helper);
        when(helper.setText(htmlContent, true)).thenReturn(helper);

        // Act
        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);

        // Assert
        assertThat(helper.getBcc()).isEqualTo(bcc);
    }

    @Test
    void sendHtmlEmail_NullTo_ThrowsMessagingException() {
        // Arrange
        String[] to = null;
        String[] cc = {"cc@example.com"};
        String[] bcc = {"bcc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act and Assert
        assertThatThrownBy(() -> emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent))
                .isInstanceOf(MessagingException.class);
    }

    @Test
    void sendHtmlEmail_EmptyTo_ThrowsMessagingException() {
        // Arrange
        String[] to = {};
        String[] cc = {"cc@example.com"};
        String[] bcc = {"bcc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act and Assert
        assertThatThrownBy(() -> emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent))
                .isInstanceOf(MessagingException.class);
    }

    @Test
    void sendHtmlEmail_NullCc_DoesNotThrowMessagingException() {
        // Arrange
        String[] to = {"to@example.com"};
        String[] cc = null;
        String[] bcc = {"bcc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act and Assert
        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);
    }

    @Test
    void sendHtmlEmail_EmptyCc_DoesNotThrowMessagingException() {
        // Arrange
        String[] to = {"to@example.com"};
        String[] cc = {};
        String[] bcc = {"bcc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act and Assert
        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);
    }

    @Test
    void sendHtmlEmail_NullBcc_DoesNotThrowMessagingException() {
        // Arrange
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String[] bcc = null;
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act and Assert
        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);
    }

    @Test
    void sendHtmlEmail_EmptyBcc_DoesNotThrowMessagingException() {
        // Arrange
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String[] bcc = {};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act and Assert
        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);
    }
}
```