package org.example.continuation.model;

public class Pokemon {
    private final String name;
    private final Type type;
    private final int maxHp;

    public Pokemon(String name, Type type, int maxHp){
        this.name=name;
        this.type=type;
        this.maxHp=maxHp;
    }

    public String getName() {
        return name;
    }

    public Type getType() {
        return type;
    }

    public int getMaxHp() {
        return maxHp;
    }
}
