package com.example.mast.model;

public class VesselFactory {
    public  static <T> Unit createVessel(T vesselType, boolean firstPlayer) {
        return new Vessel(vesselType, firstPlayer);
    }
}
