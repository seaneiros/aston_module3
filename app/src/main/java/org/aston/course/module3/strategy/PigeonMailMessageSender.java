package org.aston.course.module3.strategy;

public class PigeonMailMessageSender implements IMessageSender {

    @Override
    public void sendMessage(String message) {
      System.out.println("sent with pigeon: " + message);
    }
}
