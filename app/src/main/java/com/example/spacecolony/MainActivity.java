package com.example.spacecolony;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.spacecolony.data.Storage;
import com.example.spacecolony.model.*;

import java.util.ArrayList;


public class MainActivity extends AppCompatActivity {

    private RecyclerView rvCrew;
    private com.example.spacecolony.CrewAdapter adapter;
    private Button btnRecruit, btnMission;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // 1. THIS MUST BE FIRST
        setContentView(R.layout.activity_main);

        // 2. CONNECT THE LIST FROM XML (This must happen before refreshList)
        rvCrew = findViewById(R.id.rvCrew);
        btnRecruit = findViewById(R.id.btnRecruit);
        btnMission = findViewById(R.id.btnMission);

        // 3. LOAD DATA
        Storage.getInstance().load(this);

        // 4. NOW SET UP THE LIST
        if (rvCrew != null) {
            rvCrew.setLayoutManager(new LinearLayoutManager(this));
            refreshList();
        }

        btnRecruit.setOnClickListener(view -> showRecruitDialog());
        btnMission.setOnClickListener(view -> {
            if (Storage.getInstance().getAllCrew().size() < 2) {
                Toast.makeText(this, "Need 2 crew!", Toast.LENGTH_SHORT).show();
            } else {
                startActivity(new Intent(this, MissionActivity.class));
            }
        });
    }

    private void refreshList() {
        // Adding a "Null Guard" to prevent the crash
        if (rvCrew == null) return;

        adapter = new com.example.spacecolony.CrewAdapter(Storage.getInstance().getAllCrew());
        rvCrew.setAdapter(adapter);
    }


    private void showRecruitDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Recruit Crew Member");


        final EditText input = new EditText(this);
        input.setHint("Enter Name");
        builder.setView(input);

        // Buttons for each specialization
        builder.setItems(new CharSequence[]{"Pilot", "Engineer", "Medic", "Scientist", "Soldier"}, (dialog, which) -> {
            String name = input.getText().toString();
            if (name.isEmpty()) name = "Unknown Recruit";

            CrewMember newMember;
            switch (which) {
                case 0: newMember = new Pilot(name); break;
                case 1: newMember = new Engineer(name); break;
                case 2: newMember = new Medic(name); break;
                case 3: newMember = new Scientist(name); break;
                default: newMember = new Soldier(name); break;
            }

            Storage.getInstance().addCrew(newMember);
            Storage.getInstance().save(this);
            refreshList();
            Toast.makeText(this, name + " recruited!", Toast.LENGTH_SHORT).show();
        });

        builder.show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshList();
    }
}