package com.example.mast.model;

public class VesselFactory {
    public  static <T> Unit createVessel(T vesselType, Player player) {
        return new Vessel(vesselType, player);
    }
}
