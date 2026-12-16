package com.example.mast.game;

import com.example.mast.model.GameState;
import org.springframework.stereotype.Service;

@Service
public class GameService {

    private final GameState state = new GameState();

    public GameState newGame(){
        return state;
    }
}

