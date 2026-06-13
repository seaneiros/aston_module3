package org.aston.course.module3.strategy;

public class SmsMessageSender implements IMessageSender {

    @Override
    public void sendMessage(String message) {
      System.out.println("sent with sms: " + message);
    }
}
