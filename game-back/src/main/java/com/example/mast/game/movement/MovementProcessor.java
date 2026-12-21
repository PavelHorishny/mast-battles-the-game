package com.example.mast.game.movement;

import com.example.mast.model.Coordinates;
import com.example.mast.model.GameState;
import com.example.mast.model.Vessel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovementProcessor implements MovementService{

    @Override
    public List<Coordinates> findReachable(GameState state, Vessel vessel) {
        return List.of();
    }
}
