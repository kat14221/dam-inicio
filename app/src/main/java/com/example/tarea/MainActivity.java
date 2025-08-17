package com.example.tarea;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText txtNumero;
    private Button botonCalcular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtNumero = findViewById(R.id.txtNumero);
        botonCalcular = findViewById(R.id.botonCalcular);

        botonCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = txtNumero.getText().toString();

                if (input.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Por favor ingrese un número", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    double numero = Double.parseDouble(input);

                    if (numero < 0) {
                        Toast.makeText(getApplicationContext(), "No se puede calcular la raíz cuadrada de un número negativo", Toast.LENGTH_SHORT).show();
                    } else {
                        double raizCuadrada = Math.sqrt(numero);
                        Toast.makeText(getApplicationContext(), "La raíz cuadrada de " + numero + " es " + raizCuadrada, Toast.LENGTH_LONG).show();
                    }

                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Por favor ingrese un número válido", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}