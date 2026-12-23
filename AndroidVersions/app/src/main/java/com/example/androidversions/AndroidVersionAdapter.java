package com.example.androidversions;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.ViewHolder> {

    private final List<AndroidVersion> items;

    public AndroidVersionAdapter(List<AndroidVersion> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_android_version, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AndroidVersion item = items.get(position);

        holder.imgLogo.setImageResource(item.imageResId);
        holder.tvCodeName.setText(item.codeName);
        holder.tvVersion.setText(item.version);

        int bgColor = (position % 2 == 0)
                ? Color.parseColor("#FFFFFF")
                : Color.parseColor("#F1F5F9");
        holder.rowContainer.setBackgroundColor(bgColor);

        holder.itemView.setOnClickListener(v ->
                Toast.makeText(
                        v.getContext(),
                        "You selected: " + item.codeName + " (" + item.version + ")",
                        Toast.LENGTH_SHORT
                ).show()
        );
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgLogo;
        TextView tvCodeName, tvVersion;
        ConstraintLayout rowContainer;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgLogo = itemView.findViewById(R.id.imgLogo);
            tvCodeName = itemView.findViewById(R.id.tvCodeName);
            tvVersion = itemView.findViewById(R.id.tvVersion);
            rowContainer = itemView.findViewById(R.id.rowContainer);
        }
    }
}