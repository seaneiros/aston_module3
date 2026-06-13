package org.aston.course.module3.strategy;

public class MessageDeliveryService {
  private IMessageSender sender;

  public MessageDeliveryService(IMessageSender transport) {
    this.sender = transport;
  }

  public void setTransport(IMessageSender transport) {
    this.sender = transport;
  }

  public void send(String message) {
    sender.sendMessage(message);
  }
}
