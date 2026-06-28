package com.saniya;
abstract class Notification{
	abstract void sendMessage();
}
class EmailNotification extends Notification{
	@Override
	void sendMessage() {
		System.out.println("Email Notification: message sent successfully.");
		
	}
}
class SMSNotification extends Notification{
	@Override
	void sendMessage() {
		System.out.println("SMS Notification: Message send successfully.");
	}
}

public class NotificationDemo {
	public static void main(String[] args) {
		Notification email = new EmailNotification();
		Notification sms = new SMSNotification();
		email.sendMessage();
		sms.sendMessage();
		
	}

}
