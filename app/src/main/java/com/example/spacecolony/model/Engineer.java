package com.example.spacecolony.model;
public class Engineer extends CrewMember {
    public Engineer(String name) {
        super(name, 6, 3, 19);
        this.specialization = "Engineer";
    }
    @Override
    public String getSpecialAbilityName() { return "Quick Fix"; }
}