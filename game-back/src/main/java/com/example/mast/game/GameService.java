package com.example.mast.game;

import com.example.mast.game.map.MapService;
import com.example.mast.game.unit.UnitService;
import com.example.mast.model.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GameService {

    private final MapService mapService;
    private final UnitService unitService;

    private GameState state;

    public GameState newGame(){
        state = new GameState();
        Settings settings = new Settings(FleetSettings.STANDARD_FLEET,new MapSettings(34,32)); //should move settings to newGame argument and take it from front
        state.setMAP_HEIGHT(settings.mapSettings().height());
        state.setMAP_WIDTH(settings.mapSettings().width());
        mapService.initStandardMap(state);
        state.setDay(1);
        state.setTurn(1);
        state.setCurrentPlayer(Player.FIRST);
        unitService.createFleets(FleetSettings.STANDARD_FLEET,state);
        mapService.setPorts(state);
        unitService.setVessels(state);
        state.setWind(new Wind("W", "breeze"));
        return state;
    }
}
