package com.example.mast.game.unit;

import com.example.mast.model.FleetSettings;
import com.example.mast.model.GameState;

public interface UnitService {
    void setUpAllUnits(FleetSettings settings, GameState state);
    void createFleets(FleetSettings settings,GameState state);
    void setVessels(GameState state);
}
