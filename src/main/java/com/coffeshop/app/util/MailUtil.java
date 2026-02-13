package com.coffeshop.app.util;

import java.util.Properties;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

public class MailUtil {
	public void sendResetLink(String toEmail, String resetLink) {
        final String user = ConfigLoader.getMailUser();
        final String password = ConfigLoader.getMailPassword();

        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.naver.com");
        props.put("mail.smtp.port", "465");
        props.put("mail.smtp.auth", "true");

        props.put("mail.smtp.ssl.enable", "true"); 
        props.put("mail.smtp.ssl.trust", "smtp.naver.com");
        props.put("mail.smtp.socketFactory.port", "465");
        props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
        props.put("mail.smtp.socketFactory.fallback", "false");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(user, password);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(user, "CoffeeShop_Admin"));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(toEmail));
            message.setSubject("[CoffeeShop] 비밀번호 재설정 안내");

            String htmlContent = "<div style='font-family: Arial, sans-serif; border: 1px solid #ddd; padding: 20px; border-radius: 10px;'>"
                               + "  <h2 style='color: #4b2c20;'>비밀번호 재설정 요청</h2>"
                               + "  <p>안녕하세요. 본인의 비밀번호를 재설정하시려면 아래 버튼을 클릭하세요.</p>"
                               + "  <div style='margin: 30px 0;'>"
                               + "    <a href='" + resetLink + "' style='background-color: #4b2c20; color: white; padding: 12px 25px; text-decoration: none; border-radius: 5px; font-weight: bold;'>비밀번호 변경하기</a>"
                               + "  </div>"
                               + "  <p style='color: #888; font-size: 12px;'>이 링크는 30분 동안만 유효합니다.</p>"
                               + "</div>";

            message.setContent(htmlContent, "text/html; charset=utf-8");

            Transport.send(message);
            System.out.println(">>> [MailService] 메일 발송 완료: " + toEmail);

        } catch (Exception e) {
            System.err.println(">>> [MailService] 메일 발송 중 오류 발생");
            e.printStackTrace();
        }
    }
}
