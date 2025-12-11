package com.spring.springboot.handlers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.spring.springboot.models.SignalingMessage;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class SignalingSocketHandler extends TextWebSocketHandler {

    private final Map<String, WebSocketSession> sessions = new ConcurrentHashMap<>();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        System.out.println("New WebSocket connection: " + session.getId());
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String payload = message.getPayload();
        SignalingMessage signalingMessage = objectMapper.readValue(payload, SignalingMessage.class);

        String type = signalingMessage.getType();
        String senderId = signalingMessage.getSenderId();

        if ("join".equals(type)) {
            sessions.put(senderId, session);
            System.out.println("User " + senderId + " joined signaling.");
            return;
        }

        if ("leave".equals(type)) {
            sessions.remove(senderId);
            return;
        }

        String recipientId = signalingMessage.getRecipientId();
        WebSocketSession recipientSession = sessions.get(recipientId);

        if (recipientSession != null && recipientSession.isOpen()) {
            recipientSession.sendMessage(new TextMessage(payload));
            System.out.println("Forwarded " + type + " from " + senderId + " to " + recipientId);
        } else {
            System.out.println("Recipient " + recipientId + " not found or offline.");
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        sessions.values().remove(session);
        System.out.println("Connection closed: " + session.getId());
    }
}
