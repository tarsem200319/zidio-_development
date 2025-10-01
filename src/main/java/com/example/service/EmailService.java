//package com.example.service;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.example.DTO.EmailRequest;
//
//@Service
//
//public class EmailService<mailSender, JavaMailSender> {
//	
//	@Autowired
//	private JavaMailSender mailSender;
//	
//	public <mailSender> String sendEmail(EmailRequest request) {
//		try {
//		SimpleMailMessage message =  new SimpleMailMessage();
//		message.setText(request.to);
//		message.setSubject(request.subject);
//		message.setText(request.body);
//		
//		((Object) mailSender).send(message);
//		return "Email sent to"+request.to;
//		}catch(Exception e) {
//			return "Failed to send email"+e.getMessage();
//		}
//	}
//
//}