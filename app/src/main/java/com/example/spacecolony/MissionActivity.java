package com.example.spacecolony;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.spacecolony.data.Storage;
import com.example.spacecolony.model.CrewMember;
import com.example.spacecolony.model.Pilot;
import com.example.spacecolony.model.Soldier;
import com.example.spacecolony.model.*;

import java.util.ArrayList;

public class MissionActivity extends AppCompatActivity {
    private TextView tvLog, tvThreatHP;
    private Button btnAttack, btnFinish;
    private int threatHP = 30;
    private int turn = 0;
    private ArrayList<CrewMember> fighters = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mission);

        tvLog = findViewById(R.id.tvMissionLog);
        tvThreatHP = findViewById(R.id.tvThreatHP);
        btnAttack = findViewById(R.id.btnAttack);
        btnFinish = findViewById(R.id.btnFinishMission);

        // Get the first two crew members
        fighters.addAll(Storage.getInstance().getAllCrew());

        btnAttack.setOnClickListener(v -> executeTurn());
        btnFinish.setOnClickListener(v -> finish());
    }

    private void executeTurn() {
        if (threatHP <= 0) return;

        CrewMember attacker = fighters.get(turn % 2);
        if (attacker.currentEnergy <= 0) {
            turn++; // Skip dead member
            attacker = fighters.get(turn % 2);
        }

        // Player Deals Damage
        int dmg = attacker.skill;
        if (attacker instanceof Soldier) dmg += 3; // Soldiers deal extra damage
        if (attacker instanceof Pilot) {
            // Pilots have a chance to dodge retaliation
            if (Math.random() > 0.5) {
                tvLog.append("\n" + attacker.name + " dodged the attack!");
                return; //
            }
        }

        // Threat retaliates
        if (threatHP > 0) {
            int retaliate = 5 - attacker.resilience;
            attacker.currentEnergy -= Math.max(1, retaliate);
            tvLog.append("\nThreat hits " + attacker.name + " back!");
        }

        tvThreatHP.setText("HP: " + Math.max(0, threatHP));
        turn++;

        checkGameOver();
    }

    private void checkGameOver() {
        if (threatHP <= 0) {
            tvLog.append("\n\nVICTORY! +1 EXP for survivors.");
            for (CrewMember c : fighters) if(c.currentEnergy > 0) {
                c.experience++;
                c.restoreEnergy();
            }
            endBattle();
        } else if (fighters.get(0).currentEnergy <= 0 && fighters.get(1).currentEnergy <= 0) {
            tvLog.append("\n\nMISSION FAILED. Crew members lost.");
            Storage.getInstance().removeCrew(fighters.get(0).id);
            Storage.getInstance().removeCrew(fighters.get(1).id);
            endBattle();
        }
    }

    private void endBattle() {
        btnAttack.setVisibility(View.GONE);
        btnFinish.setVisibility(View.VISIBLE);

        Storage.getInstance().save(this);
    }
}