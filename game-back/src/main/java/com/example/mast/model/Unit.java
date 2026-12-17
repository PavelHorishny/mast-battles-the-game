package com.example.mast.model;

public interface Unit {
    void place();
    void takeDamage(int damage);
    void repair();
    void destroy();
    void makeShot(int damage);
    void build();
    UnitType getUnitType();
    void setId(String id);
    String getId();
    void setPosition(Coordinates coordinates);
}
