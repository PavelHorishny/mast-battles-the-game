package com.example.mast.model;

public abstract class UnitFactory {
    public static <T> Unit create(Player player, T unitType) {

        if(unitType instanceof VesselType){
            return VesselFactory.createVessel(unitType, player);
        }else {
            return FortificationFactory.createFortification(unitType, player);
        }

    }
}
