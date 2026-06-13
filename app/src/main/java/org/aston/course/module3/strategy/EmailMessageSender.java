package org.aston.course.module3.strategy;

public class EmailMessageSender implements IMessageSender {

    @Override
    public void sendMessage(String message) {
      System.out.println("sent with email: " + message);
    }
}
