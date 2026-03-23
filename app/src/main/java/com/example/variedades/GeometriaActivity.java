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

import java.util.Locale;

public class GeometriaActivity extends AppCompatActivity {

    private EditText etX, etY;
    private Button btnCalcular;
    private TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_geometria);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etX = findViewById(R.id.etPuntoX);
        etY = findViewById(R.id.etPuntoY);
        btnCalcular = findViewById(R.id.btnCalcularDistancia);
        tvResultado = findViewById(R.id.tvResultadoGeometria);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcularDistancia();
            }
        });
    }

    private void calcularDistancia() {
        String sX = etX.getText().toString();
        String sY = etY.getText().toString();

        if (sX.isEmpty() || sY.isEmpty()) {
            Toast.makeText(this, "Por favor ingrese ambos puntos", Toast.LENGTH_SHORT).show();
            return;
        }

        double x = Double.parseDouble(sX);
        double y = Double.parseDouble(sY);

        // d = sqrt(x^2 + y^2)
        double distancia = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));

        tvResultado.setText(String.format(Locale.getDefault(), "%s %.2f", getString(R.string.resultado_distancia), distancia));
    }
}