package com.example.mast.game.map;

import com.example.mast.model.GameState;
import com.example.mast.model.SurfaceType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MapProcessorTest {

    private final GameState state = new GameState();
    private final MapProcessor mapProcessor = new MapProcessor();

    @Test
    void checkTypesOfCertainUnits(){
        System.out.println(state.toString());
        mapProcessor.initStandardMap(state);
        assertEquals(SurfaceType.WATER, state.getMap()[0][0].getSurfaceType());
    }

}