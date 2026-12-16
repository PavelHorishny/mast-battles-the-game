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
        mapProcessor.initStandardMap(state);
        assertEquals(SurfaceType.WATER, state.getMap()[0][0].getSurfaceType());
    }

    @Test
    void mapHasRowsByYAndColumnsByX() {
        mapProcessor.initStandardMap(state);

        assertEquals(32, state.getMap().length);      // строк = высота
        assertEquals(34, state.getMap()[0].length);   // столбцов = ширина
    }

    @Test
    void landFromMockIsPlacedAtXY() {
        mapProcessor.initStandardMap(state);

        // в MockedData есть Coordinates(0, 22): x = 0, y = 22
        assertEquals(SurfaceType.LAND, state.getMap()[22][0].getSurfaceType());
    }
}