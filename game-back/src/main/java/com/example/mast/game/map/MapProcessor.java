package com.example.mast.game.map;

import com.example.mast.mock.MockedData;
import com.example.mast.model.GameState;
import com.example.mast.model.Surface;
import com.example.mast.model.SurfaceType;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class MapProcessor implements MapService{

    private final int HEIGHT = 32;
    private final int WIDTH = 34;

    @Override
    public void initStandardMap(GameState state) {

        state.setMap(new Surface[HEIGHT][WIDTH]);

        for( Surface [] row : state.getMap()){
            Arrays.setAll(row, x -> new Surface(SurfaceType.WATER));
        }

        MockedData.LAND.forEach(coordinates ->
            state.getMap()[coordinates.axisY()][coordinates.axisX()].setSurfaceType(SurfaceType.LAND)
        );
    }
}
