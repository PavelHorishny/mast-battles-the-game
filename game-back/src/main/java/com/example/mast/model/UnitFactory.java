package com.example.mast.model;

public abstract class UnitFactory {
    public static <T> Unit create(boolean firstPlayer, T unitType) {

        if(unitType instanceof VesselType){
            return VesselFactory.createVessel(unitType, firstPlayer);
        }else {
            return FortificationFactory.createFortification(unitType, firstPlayer);
        }

    }
}
