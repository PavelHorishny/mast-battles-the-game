package com.example.mast.game.map;

import com.example.mast.mock.MockedData;
import com.example.mast.model.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class MapProcessor implements MapService{

    @Override
    public void initStandardMap(GameState state) {

        state.setMap(new Surface[state.getMAP_HEIGHT()][state.getMAP_WIDTH()]);

        for( Surface [] row : state.getMap()){
            Arrays.setAll(row, x -> new Surface(SurfaceType.WATER));
        }

        MockedData.LAND.forEach(coordinates ->
            state.getMap()[coordinates.axisY()][coordinates.axisX()].setSurfaceType(SurfaceType.LAND)
        );
    }

    @Override
    public void setPorts(GameState state) {
        state.getFleets().forEach(((player, units) -> units.stream().filter(Fortification.class::isInstance)
                .map(Fortification.class::cast).forEach(fortification -> findPort(fortification,state))));
    }

    private void findPort(Fortification fortification, GameState state) {
        List<Coordinates> coordinatesList = new ArrayList<>();
        Arrays.stream(CardinalPoint.values()).forEach(cardinalPoint -> {
            int x = fortification.getCoordinates().axisX()+cardinalPoint.getAxisX();
            int y = fortification.getCoordinates().axisY()+cardinalPoint.getAxisY();
            if(isValidCoordinate(x,y,state)) {
                Coordinates coordinates = new Coordinates(x, y);

                if (isWater(coordinates, state.getMap())) {
                    setPort(coordinates, state.getMap());
                    coordinatesList.add(coordinates);
                }
            }
        });
        fortification.setPort(coordinatesList);
    }

    private void setPort(Coordinates coordinates, Surface[][] map) {
        map[coordinates.axisY()][coordinates.axisX()].setSurfaceType(SurfaceType.PORT);
    }

    private boolean isWater(Coordinates coordinates,Surface [] [] map){
        return map[coordinates.axisY()][coordinates.axisX()].getSurfaceType() == SurfaceType.WATER;
    }

    boolean isValidCoordinate(int axisX, int axisY,GameState state){
        return axisX >= 0 && axisX < state.getMAP_WIDTH() && axisY >= 0 && axisY < state.getMAP_HEIGHT();
    }
}
