package com.example.spacecolony.data;
import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import com.example.spacecolony.model.CrewMember;
import java.util.ArrayList;
import java.util.HashMap;

public class Storage {
    private static Storage instance;
    private HashMap<Integer, CrewMember> crewMap = new HashMap<>();
    private int idCounter = 0;


    public static Storage getInstance() {
        if (instance == null) {
            instance = new Storage();
        }
        return instance;
    }

    public void addCrew(CrewMember member) {
        member.id = idCounter++;
        crewMap.put(member.id, member);
    }
    public void save(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("ColonyPrefs", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        Gson gson = new Gson();
        String json = gson.toJson(crewMap);
        editor.putString("crewData", json);
        editor.apply();
    }

    public void load(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("ColonyPrefs", Context.MODE_PRIVATE);
        String json = prefs.getString("crewData", null);
        if (json != null) {
            Gson gson = new Gson();
            Type type = new TypeToken<HashMap<Integer, CrewMember>>(){}.getType();
            crewMap = gson.fromJson(json, type);
            // Reset counter based on highest ID
            for (Integer id : crewMap.keySet()) if (id >= idCounter) idCounter = id + 1;
        }
    }
    public ArrayList<CrewMember> getAllCrew() {
        return new ArrayList<>(crewMap.values());
    }

    public void removeCrew(int id) {
        crewMap.remove(id);
    }
}