package com.example.mast.game.movement;

import com.example.mast.model.Coordinates;
import com.example.mast.model.GameState;
import com.example.mast.model.Vessel;

import java.util.List;

public interface MovementService {
    List<Coordinates> findReachable(GameState state, Vessel vessel);
}
