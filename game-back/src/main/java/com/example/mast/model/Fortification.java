package com.example.mast.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;


@ToString
@Getter
public class Fortification implements Unit {
    private final UnitType unitType;
    private final FortificationType fortificationType;
    @Setter
    private Player player;
    private String type;
    private String id;
    private int fire_range;
    private int hit_points;
    private int shots;
    private int movePoints;
    private Coordinates coordinates;
    @Setter
    private List <Coordinates> port;

    public <T> Fortification(T fortificationType, Player player) {
        this.player = player;
        this.unitType = UnitType.FORTIFICATION;
        this.fortificationType = (FortificationType) fortificationType;
        build();
    }

    @Override
    public void place() {

    }

    @Override
    public void takeDamage(int damage) {

    }

    @Override
    public void repair() {

    }

    @Override
    public void destroy() {

    }

    @Override
    public void makeShot(int damage) {

    }

    @Override
    public void build() {
        this.type = fortificationType.name();
        this.hit_points = fortificationType.getHit_points();
        this.shots = fortificationType.getShots();
        this.fire_range = fortificationType.getFire_range();
        this.movePoints = fortificationType.getMovePoints();
    }

    @Override
    public void setId(String id) {
        this.id = id;
    }

    @Override
    public void setPosition(Coordinates coordinates) {
        this.coordinates = coordinates;
    }
}
