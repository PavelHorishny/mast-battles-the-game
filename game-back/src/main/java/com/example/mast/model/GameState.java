package com.example.mast.model;

import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
public class GameState {
    private Surface [] [] map;
    private Map <Player , Unit> fleet = new HashMap<>();
    int day;
    Player move;
}
