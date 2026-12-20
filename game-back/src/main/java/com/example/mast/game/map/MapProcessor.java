package com.example.mast.game.map;

import com.example.mast.mock.MockedData;
import com.example.mast.model.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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

    @Override
    public void setPorts(GameState state) {
        state.getFleets().forEach(((player, units) -> units.stream().filter(Fortification.class::isInstance)
                .map(Fortification.class::cast).forEach(fortification -> findPort(fortification,state.getMap()))));
    }

    private void findPort(Fortification fortification, Surface[][] map) {
        List<Coordinates> coordinatesList = new ArrayList<>();
        Arrays.stream(CardinalPoint.cardinalPoints).forEach(cardinalPoint -> {
            Coordinates coordinates;
            int x = fortification.getCoordinates().axisX()+cardinalPoint.getAxisX();
            int y = fortification.getCoordinates().axisY()+cardinalPoint.getAxisY();
            if(isValidCoordinate(x,y)) {
                coordinates = new Coordinates(x, y);

                if (isWater(coordinates, map)) {
                    setPort(coordinates, map);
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

    boolean isValidCoordinate(int axisX, int axisY){
        return axisX >= 0 && axisX < WIDTH && axisY >= 0 && axisY < HEIGHT;
    }
}
