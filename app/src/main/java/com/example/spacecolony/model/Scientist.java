package com.example.spacecolony.model;
public class Scientist extends CrewMember {
    public Scientist(String name) {
        super(name, 8, 1, 17);
        this.specialization = "Scientist";
    }
    @Override
    public String getSpecialAbilityName() { return "Analyze Weakness"; }
}