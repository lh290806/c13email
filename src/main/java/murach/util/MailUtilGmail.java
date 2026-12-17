package murach.util;

import jakarta.mail.Address;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.util.Properties;

public class MailUtilGmail {

    public static void sendMail(String to, String from,
                                String subject, String body, boolean bodyIsHTML)
            throws MessagingException {

        // 1. Khởi tạo Mail Session cho Gmail SMTP (SSL port 465)
        Properties props = new Properties();
        props.put("mail.transport.protocol", "smtps");
        props.put("mail.smtps.host", "smtp.gmail.com");
        props.put("mail.smtps.port", "465");
        props.put("mail.smtps.auth", "true");
        props.put("mail.smtps.quitwait", "false");

        Session session = Session.getInstance(props);
        session.setDebug(true);

        // 2. Tạo đối tượng MimeMessage
        Message message = new MimeMessage(session);
        message.setSubject(subject);
        if (bodyIsHTML) {
            message.setContent(body, "text/html; charset=UTF-8");
        } else {
            message.setText(body);
        }

        // 3. Gán địa chỉ người gửi và người nhận
        Address fromAddress = new InternetAddress(from);
        Address toAddress = new InternetAddress(to);
        message.setFrom(fromAddress);
        message.setRecipient(Message.RecipientType.TO, toAddress);

        // 4. Kết nối và gửi email (đọc từ biến môi trường)
        String smtpUser = System.getenv("MAIL_USER");
        String smtpPass = System.getenv("MAIL_PASSWORD"); // Phải là App Password 16 ký tự

        Transport transport = session.getTransport();
        transport.connect("smtp.gmail.com", 465, smtpUser, smtpPass);
        transport.sendMessage(message, message.getAllRecipients());
        transport.close();
    }
}