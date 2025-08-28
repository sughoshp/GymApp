package com.example.gym.rabbitmq;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class Publisher {
    public static void main(String[] args) throws IOException, TimeoutException {
        // This is a placeholder for the RabbitMQ publisher logic.
        ConnectionFactory factory = new ConnectionFactory();
        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        String[] messages = {"First message", "Second message", "Third message",
                "Fourth message", "Fifth message"};
        for (String message : messages) {
            channel.basicPublish("", "Queue-1", null, message.getBytes());
        }
        channel.close();
        connection.close();

    }
}
