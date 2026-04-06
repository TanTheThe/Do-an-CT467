/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

/**
 *
 * @author PC
 */
public class EmailUtil {

    private static final String SENDER_EMAIL = "the63574@gmail.com";
    private static final String SENDER_PASSWORD = "bqbq lkcg dfqg cdwl";

    private static Session createSession() {
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        return Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(SENDER_EMAIL, SENDER_PASSWORD);
            }
        });
    }

    public static boolean sendOtpEmail(String recipientEmail, String otp) {
        try {
            Session session = createSession();

            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(SENDER_EMAIL));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipientEmail));
            message.setSubject("Mã OTP đặt lại mật khẩu - Account Manager");

            String htmlContent
                    = "<div style='font-family: Arial, sans-serif; max-width: 500px;'>"
                    + "  <h2 style='color: #2c3e50;'>Đặt lại mật khẩu</h2>"
                    + "  <p>Xin chào,</p>"
                    + "  <p>Chúng tôi nhận được yêu cầu đặt lại mật khẩu cho tài khoản của bạn.</p>"
                    + "  <p>Mã OTP của bạn là:</p>"
                    + "  <div style='background:#f0f4ff; padding:16px; text-align:center;"
                    + "              border-radius:8px; margin:16px 0;'>"
                    + "    <span style='font-size:32px; font-weight:bold; "
                    + "                 letter-spacing:8px; color:#3498db;'>" + otp + "</span>"
                    + "  </div>"
                    + "  <p style='color:#e74c3c;'><strong>Mã có hiệu lực trong 5 phút.</strong></p>"
                    + "  <p>Nếu bạn không yêu cầu đặt lại mật khẩu, hãy bỏ qua email này.</p>"
                    + "  <hr style='border:none; border-top:1px solid #eee;'/>"
                    + "  <p style='color:#999; font-size:12px;'>Account Manager System</p>"
                    + "</div>";

            message.setContent(htmlContent, "text/html; charset=UTF-8");
            Transport.send(message);

            System.out.println("✅ Đã gửi OTP tới: " + recipientEmail);
            return true;

        } catch (MessagingException e) {
            System.out.println("❌ Gửi mail thất bại: " + e.getMessage());
            return false;
        }
    }
}
