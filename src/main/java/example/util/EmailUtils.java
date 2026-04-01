package example.util;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import jakarta.mail.internet.MimeMessage;

@Component
public class EmailUtils {

    @Autowired
    private JavaMailSender mailSender;

    public boolean sendEmail(String subject, String body, String to, File f) {
        try {
            // Create a new MIME message
            MimeMessage mimeMsg = mailSender.createMimeMessage();

            // Enable multipart (true) for attachments and HTML content
            MimeMessageHelper helper = new MimeMessageHelper(mimeMsg, true);

            // Set email details
            helper.setSubject(subject);
            helper.setText(body, true); // true enables HTML body
            helper.setTo(to);

            // Attach file using FileSystemResource for compatibility
            FileSystemResource fileResource = new FileSystemResource(f);
            helper.addAttachment(f.getName(), fileResource);

            // Send the email
            mailSender.send(mimeMsg);

            return true; // Success
        } catch (Exception e) {
            e.printStackTrace();
            return false; // Failure
        }
    }
}