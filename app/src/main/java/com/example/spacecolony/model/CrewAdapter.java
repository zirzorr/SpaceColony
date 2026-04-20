package com.example.spacecolony;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.spacecolony.model.CrewMember;
import java.util.ArrayList;

public class CrewAdapter extends RecyclerView.Adapter<CrewAdapter.CrewViewHolder> {
    private ArrayList<CrewMember> crewList;

    public CrewAdapter(ArrayList<CrewMember> crewList) {
        this.crewList = crewList;
    }

    @NonNull
    @Override
    public CrewViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.crew_item, parent, false);
        return new CrewViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CrewViewHolder holder, int position) {
        CrewMember m = crewList.get(position);
        holder.tvName.setText(m.name);
        holder.tvInfo.setText(m.specialization + " | Skill: " + m.skill + " | Energy: " + m.currentEnergy);

        // Bonus: Long click to train
        holder.itemView.setOnLongClickListener(v -> {
            m.train();
            notifyItemChanged(position);
            return true;
        });
    }

    @Override
    public int getItemCount() { return crewList.size(); }

    public static class CrewViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvInfo;
        public CrewViewHolder(View v) {
            super(v);
            tvName = v.findViewById(R.id.tvCrewName);
            tvInfo = v.findViewById(R.id.tvCrewStats);
        }
    }
}