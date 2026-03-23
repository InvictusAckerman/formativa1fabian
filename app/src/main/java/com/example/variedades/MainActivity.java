package com.example.variedades;

import android.annotation.SuppressLint;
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

public class MainActivity extends AppCompatActivity {

    TextView mensaje;
    Button suma, resta, mul, div;
    EditText n1, n2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mensaje = (TextView) findViewById(R.id.txvmensaje);
        suma = (Button) findViewById(R.id.btnsuma);
        resta = (Button) findViewById(R.id.btnresta);
        mul = (Button) findViewById(R.id.btnmultiplicar);
        div = (Button) findViewById(R.id.btndividir);
        n1 = (EditText) findViewById(R.id.txt1);
        n2 = (EditText) findViewById(R.id.txt2);

        suma.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate('+');
            }
        });

        resta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate('-');
            }
        });

        mul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate('*');
            }
        });

        div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate('/');
            }
        });
    }

    private void calculate(char operator) {
        String s1 = n1.getText().toString();
        String s2 = n2.getText().toString();

        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(this, "Por favor ingrese ambos números", Toast.LENGTH_SHORT).show();
            return;
        }

        double num1 = Double.parseDouble(s1);
        double num2 = Double.parseDouble(s2);
        double result = 0;
        String operation = "";

        switch (operator) {
            case '+':
                result = num1 + num2;
                operation = "suma";
                break;
            case '-':
                result = num1 - num2;
                operation = "resta";
                break;
            case '*':
                result = num1 * num2;
                operation = "multiplicación";
                break;
            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                    operation = "división";
                } else {
                    Toast.makeText(this, "No se puede dividir por cero", Toast.LENGTH_SHORT).show();
                    return;
                }
                break;
        }

        Toast.makeText(getApplicationContext(), "La " + operation + " es " + result, Toast.LENGTH_LONG).show();
    }
}