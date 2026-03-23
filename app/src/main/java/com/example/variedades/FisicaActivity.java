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

public class FisicaActivity extends AppCompatActivity {

    private EditText etV0, etA, etT;
    private Button btnCalcular;
    private TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fisica);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etV0 = findViewById(R.id.etVInicial);
        etA = findViewById(R.id.etAceleracion);
        etT = findViewById(R.id.etTiempo);
        btnCalcular = findViewById(R.id.btnCalcularVF);
        tvResultado = findViewById(R.id.tvResultadoFisica);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcularVelocidadFinal();
            }
        });
    }

    private void calcularVelocidadFinal() {
        String sV0 = etV0.getText().toString();
        String sA = etA.getText().toString();
        String sT = etT.getText().toString();

        if (sV0.isEmpty() || sA.isEmpty() || sT.isEmpty()) {
            Toast.makeText(this, "Por favor complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        double v0 = Double.parseDouble(sV0);
        double a = Double.parseDouble(sA);
        double t = Double.parseDouble(sT);

        // vf = v0 + a * t
        double vf = v0 + (a * t);

        tvResultado.setText(getString(R.string.resultado_vf) + vf + " m/s");
    }
}