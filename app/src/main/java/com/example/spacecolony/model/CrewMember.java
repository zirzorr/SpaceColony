package com.example.spacecolony.model;
import java.io.Serializable;


public abstract class CrewMember implements Serializable {
    public String name, specialization;
    public int skill, resilience, maxEnergy, currentEnergy, experience, id;

    public CrewMember(String name, int skill, int resilience, int maxEnergy) {
        this.name = name;
        this.skill = skill;
        this.resilience = resilience;
        this.maxEnergy = maxEnergy;
        this.currentEnergy = maxEnergy;
        this.experience = 0;
    }


    public abstract String getSpecialAbilityName();

    public void train() {
        this.experience += 2;
    }

    public void restoreEnergy() {
        this.currentEnergy = this.maxEnergy;
    }
}