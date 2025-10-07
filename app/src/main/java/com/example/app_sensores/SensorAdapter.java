package com.example.app_sensores;

import android.hardware.Sensor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SensorAdapter extends RecyclerView.Adapter<SensorAdapter.SensorVH> {

    private final List<Sensor> data;

    public SensorAdapter(List<Sensor> data) {
        this.data = data;
    }

    static class SensorVH extends RecyclerView.ViewHolder {
        TextView tvName, tvType, tvVendor, tvVersion, tvPower, tvResolution, tvRange, tvMinDelay;

        SensorVH(@NonNull View itemView) {
            super(itemView);
            tvName       = itemView.findViewById(R.id.tvName);
            tvType       = itemView.findViewById(R.id.tvType);
            tvVendor     = itemView.findViewById(R.id.tvVendor);
            tvVersion    = itemView.findViewById(R.id.tvVersion);
            tvPower      = itemView.findViewById(R.id.tvPower);
            tvResolution = itemView.findViewById(R.id.tvResolution);
            tvRange      = itemView.findViewById(R.id.tvRange);
            tvMinDelay   = itemView.findViewById(R.id.tvMinDelay);
        }

        void bind(Sensor s) {
            String typeStr = s.getStringType();
            if (typeStr == null || typeStr.isEmpty()) typeStr = "TYPE_" + s.getType();

            tvName.setText(s.getName());
            tvType.setText("Tipo: " + typeStr);
            tvVendor.setText("Vendor: " + s.getVendor());
            tvVersion.setText("Versión: " + s.getVersion());
            tvPower.setText("Power: " + s.getPower() + " mA");
            tvResolution.setText("Resolución: " + s.getResolution());
            tvRange.setText("Rango máx.: " + s.getMaximumRange());
            tvMinDelay.setText("Min delay: " + (s.getMinDelay() == 0 ? "on-change" : s.getMinDelay() + " μs"));
        }
    }

    @NonNull
    @Override
    public SensorVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_sensor, parent, false);
        return new SensorVH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull SensorVH holder, int position) {
        holder.bind(data.get(position));
    }

    @Override
    public int getItemCount() {
        return data.size();
    }
}
