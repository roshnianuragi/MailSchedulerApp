package com.work.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.work.record.RequestWork;
import com.work.service.EmailService;

@RestController
public class MailWorkController {

	@Autowired
	private EmailService emailService;

	@PostMapping("/sendMail")
	public String sendMail(@RequestBody RequestWork request) {
		emailService.sendMail(request.toEmail(), request.subject(), request.body(), request.filePath());

		return "Send Successfully...";
	}

}
