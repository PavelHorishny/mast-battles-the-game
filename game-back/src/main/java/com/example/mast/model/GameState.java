package com.example.mast.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@ToString
public class GameState {
    private int MAP_HEIGHT;
    private int MAP_WIDTH;
    private Surface [] [] map;
    private Map <Player , List<Unit>> fleets = new EnumMap<>(Player.class);
    private List<Coordinates> reachable;
    private int day;
    private int turn;
    private Player currentPlayer;
    private Wind wind;
}
