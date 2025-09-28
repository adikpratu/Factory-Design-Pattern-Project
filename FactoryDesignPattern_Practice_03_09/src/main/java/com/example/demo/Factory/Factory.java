package com.example.demo.Factory;

import com.example.demo.service.EmailNotificationServiceImpl;
import com.example.demo.service.NotificationService;
import com.example.demo.service.SmsNotificationServiceImpl;

public class Factory {
public static NotificationService ceateNotificationService(String type) {
	if(type.equals("Sms")){
		return new SmsNotificationServiceImpl();
		
	}
	if(type.equals("Email")) {
		return new EmailNotificationServiceImpl();
	}
	return null;
}
}