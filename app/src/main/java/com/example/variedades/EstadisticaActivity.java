package com.example.variedades;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EstadisticaActivity extends AppCompatActivity {

    private EditText etDatos;
    private Button btnOrdenar;
    private TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_estadistica);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etDatos = findViewById(R.id.etDatos);
        btnOrdenar = findViewById(R.id.btnOrdenar);
        tvResultado = findViewById(R.id.tvResultadoEstadistica);

        btnOrdenar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ordenarDatos();
            }
        });
    }

    private void ordenarDatos() {
        String input = etDatos.getText().toString();

        if (input.isEmpty()) {
            Toast.makeText(this, "Ingrese datos separados por coma", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            String[] parts = input.split(",");
            List<Double> numeros = new ArrayList<>();
            for (String part : parts) {
                numeros.add(Double.parseDouble(part.trim()));
            }

            Collections.sort(numeros);

            StringBuilder resultado = new StringBuilder(getString(R.string.resultado_ordenado));
            for (int i = 0; i < numeros.size(); i++) {
                resultado.append(numeros.get(i));
                if (i < numeros.size() - 1) {
                    resultado.append(", ");
                }
            }

            tvResultado.setText(resultado.toString());

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Asegúrese de que todos los datos sean numéricos y estén separados por coma", Toast.LENGTH_SHORT).show();
        }
    }
}