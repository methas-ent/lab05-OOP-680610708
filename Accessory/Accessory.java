package Accessory;
import Character.Character;

public interface Accessory {
    String getName();                 //**
    int getLevel();                   //**
    Character getOwner();             //**
    void setOwner(Character owner);   //**
    void levelUpAccs();
    int getBonusDamage();
}
