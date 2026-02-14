package com.davidniu;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMailMessage;
import org.springframework.mail.javamail.MimeMessageHelper;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.io.File;

@SpringBootTest
class Springboot09TestApplicationTests {
    @Autowired
    JavaMailSenderImpl mailSender;
    @Test
    void contextLoads() {
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setSubject("测试邮件");
        mailMessage.setText("这是一条测试邮件");
        mailMessage.setTo("412848399@qq.com");
        mailMessage.setFrom("412848399@qq.com");
        mailSender.send(mailMessage);
    }

    @Test
    void contextLoads2() throws MessagingException {
        MimeMessage mimeMessage = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage,true);
        helper.setSubject("测试邮件mime");
        helper.setText("<p style='color:red>这是一条测试邮件mime</p>", true);
        //附件
        helper.addAttachment("test.txt", new File("d:\\Users\\david\\Pictures\\1.jpg"));
        //图片
        helper.addAttachment("logo.png", new File("d:\\Users\\david\\Pictures\\logo.png"));


        helper.setTo("412848399@qq.com");
        helper.setFrom("412848399@qq.com");

        mailSender.send(mimeMessage);
    }


    public void sendMessage(Boolean html,String subject,String text) throws MessagingException {
        MimeMessage mimeMessage = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage,html);
        helper.setSubject(subject);
        helper.setText(text, true);
        //附件
        helper.addAttachment("test.txt", new File("d:\\Users\\david\\Pictures\\1.jpg"));
        //图片
        helper.addAttachment("logo.png", new File("d:\\Users\\david\\Pictures\\logo.png"));


        helper.setTo("412848399@qq.com");
        helper.setFrom("412848399@qq.com");

        mailSender.send(mimeMessage);
    }

}
