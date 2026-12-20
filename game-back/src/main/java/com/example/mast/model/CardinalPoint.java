package com.example.mast.model;

import lombok.Getter;


@Getter
public enum CardinalPoint {
    NORTH("N","North", 0,-1),
    SOUTH("S", "South", 0,1),
    WEST("W","West", -1,0),
    EAST("E","East", 1,0),
    NORTH_WEST("NW","North West", -1,-1),
    NORTH_EAST("NE","North East", 1,-1),
    SOUTH_WEST("SW","South West", -1,1),
    SOUTH_EAST("SE","South East", 1,1);

    private final String name;
    private final String description;
    private final int axisX;
    private final int axisY;

    CardinalPoint(String name, String description,int axisX, int axisY){
        this.name = name;
        this.description = description;
        this.axisX = axisX;
        this.axisY = axisY;
    }

    public static final CardinalPoint[] cardinalPoints = new CardinalPoint[]{
            NORTH,SOUTH,WEST,EAST,NORTH_WEST,NORTH_EAST,SOUTH_WEST,SOUTH_EAST
    };
}
