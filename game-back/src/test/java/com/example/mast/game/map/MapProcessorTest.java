package com.example.mast.game.map;

import com.example.mast.model.GameState;
import com.example.mast.model.SurfaceType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MapProcessorTest {

    private final GameState state = new GameState();
    private final MapProcessor mapProcessor = new MapProcessor();

    @BeforeEach
    void setUp() {
        state.setMAP_WIDTH(34);
        state.setMAP_HEIGHT(32);
    }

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

    @Test
    void checkValidBehavior(){
        assertTrue(mapProcessor.isValidCoordinate(0,12,state));
        assertFalse(mapProcessor.isValidCoordinate(-1,12,state));
        assertFalse(mapProcessor.isValidCoordinate(-1,37,state));
        assertFalse(mapProcessor.isValidCoordinate(2,37,state));
        assertTrue(mapProcessor.isValidCoordinate(2,23,state));
    }
}