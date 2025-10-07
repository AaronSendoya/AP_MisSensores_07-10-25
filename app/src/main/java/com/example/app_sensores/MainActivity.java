package com.example.app_sensores;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvSensores;
    private Button btnSensores;

    private SensorManager gestorSensores;
    private final List<Sensor> sensores = new ArrayList<>();
    private SensorAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvSensores = findViewById(R.id.rvSensores);
        btnSensores = findViewById(R.id.btnSensores);

        rvSensores.setLayoutManager(new GridLayoutManager(this, 2));
        rvSensores.setHasFixedSize(true);

        adapter = new SensorAdapter(sensores);
        rvSensores.setAdapter(adapter);

        gestorSensores = (SensorManager) getSystemService(SENSOR_SERVICE);

        btnSensores.setOnClickListener(v -> {
            cargarSensores();
            Toast.makeText(this, "Lista actualizada", Toast.LENGTH_SHORT).show();
        });

        cargarSensores();
    }

    private static final int MAX_TO_SHOW = 6;

    private void cargarSensores() {
        List<Sensor> lista = gestorSensores.getSensorList(Sensor.TYPE_ALL);

        sensores.clear();
        int n = Math.min(MAX_TO_SHOW, lista.size());
        sensores.addAll(lista.subList(0, n));

        adapter.notifyDataSetChanged();
    }

}