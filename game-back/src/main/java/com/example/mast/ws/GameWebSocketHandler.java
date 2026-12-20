package com.example.mast.ws;

import com.example.mast.game.GameService;
import com.example.mast.model.GameState;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import tools.jackson.databind.json.JsonMapper;



@Component
@RequiredArgsConstructor
public class GameWebSocketHandler extends TextWebSocketHandler {

    private final JsonMapper jsonMapper;
    private final GameService gameService;

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        System.out.println("Client connected: " + session.getId());
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        Message text = jsonMapper.readValue(message.getPayload(), Message.class);
        switch (text.action()){
            case NEW_GAME -> {
                GameState state = gameService.newGame();
                String json = jsonMapper.writeValueAsString(state);
                session.sendMessage(new TextMessage(json));
            }
            default -> System.out.println("No implementation yet");
        }
    }
}
