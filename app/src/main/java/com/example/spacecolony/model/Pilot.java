package com.example.spacecolony.model;
public class Pilot extends CrewMember {
    public Pilot(String name) {
        super(name, 5, 4, 20); // Stats from Table 1
        this.specialization = "Pilot";
    }
    @Override
    public String getSpecialAbilityName() { return "Evasive Flyby"; }
}
