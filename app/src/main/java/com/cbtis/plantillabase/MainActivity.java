package com.cbtis.plantillabase;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText inputNombre;
    Button btnGuardar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputNombre = findViewById(R.id.inputNombre);
        btnGuardar = findViewById(R.id.btnGuardar);

        SharedPreferences prefs = getSharedPreferences("datos", MODE_PRIVATE);

        btnGuardar.setOnClickListener(v -> {
            String nombre = inputNombre.getText().toString();

            prefs.edit().putString("nombre", nombre).apply();

            Toast.makeText(this, "Guardado", Toast.LENGTH_SHORT).show();
        });
    }
}