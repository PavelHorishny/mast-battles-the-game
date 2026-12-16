package com.example.mast.model;

public class FortificationFactory {
    public static <T> Unit createFortification(T fortificationType, Player player) {
        return new Fortification(fortificationType, player);
    }
}
