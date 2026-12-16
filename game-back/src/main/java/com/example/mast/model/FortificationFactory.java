package com.example.mast.model;

public class FortificationFactory {
    public static <T> Unit createFortification(T fortificationType, boolean firstPlayer) {
        return new Fortification(fortificationType, firstPlayer);
    }
}
