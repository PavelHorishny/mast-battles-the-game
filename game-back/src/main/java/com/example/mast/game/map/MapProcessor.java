package com.example.mast.game.map;

import com.example.mast.mock.MockedData;
import com.example.mast.model.GameState;
import com.example.mast.model.Surface;
import com.example.mast.model.SurfaceType;

import java.util.Arrays;

public class MapProcessor implements MapService{
    @Override
    public void initStandardMap(GameState state) {

        state.setMap(new Surface[34][32]);
        for (int i = 0; i < state.getMap().length; i++) {
            for (int j = 0; j < state.getMap()[i].length; j++) {
                state.getMap()[i][j] = new Surface(SurfaceType.WATER);
            }
        }

        MockedData.LAND.forEach(coordinates -> {
            state.getMap()[coordinates.axisX()][coordinates.axisY()].setSurfaceType(SurfaceType.LAND);
        });
    }
}
