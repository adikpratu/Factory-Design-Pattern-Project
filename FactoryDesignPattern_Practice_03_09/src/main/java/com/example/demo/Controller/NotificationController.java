package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Factory.Factory;
import com.example.demo.service.NotificationService;
@RestController
public class NotificationController {
	@GetMapping("send/{type}")
public String SendNotification(@PathVariable  String type) {
		
		NotificationService ns = Factory.ceateNotificationService(type);
		ns.sendNotification();
return "send notification successfully";

}
}