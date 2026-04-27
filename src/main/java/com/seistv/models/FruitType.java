package com.seistv.models;

public enum FruitType {
    RED_APPLE(0.50),
    PINK_BERRY(0.35),
    MAGENTA_FRUIT(0.15);

    final double weight;

    FruitType(double weight) {
        this.weight = weight;
    }
}
