package com.example.mast.game.map;

import com.example.mast.model.GameState;

public interface MapService {
    void initStandardMap(GameState state);
    void setPorts(GameState state);
}
