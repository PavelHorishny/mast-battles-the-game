package com.example.mast.game.map;

import com.example.mast.mock.MockedData;
import com.example.mast.model.GameState;
import com.example.mast.model.Surface;
import com.example.mast.model.SurfaceType;

import java.util.Arrays;

public class MapProcessor implements MapService{
    @Override
    public void initStandardMap(GameState state) {
        Surface [] [] map = state.getMap();
        map = new Surface[34][32];
        Arrays.stream(map).forEach(el -> el = new Surface);
       state.setMap(new Surface[34][32]);
        System.out.println(state.getMap()[0][0].getSurfaceType());
        Arrays.stream(state.getMap()).forEach(surfaces -> Arrays.stream(surfaces).forEach(el -> new Surface);
        MockedData.LAND.forEach(coordinates -> state.getMap()[coordinates.axisX()][coordinates.axisY()].setSurfaceType(SurfaceType.LAND));

    }
}
