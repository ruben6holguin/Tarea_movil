package com.example.myapplication;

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

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText edtNumero;
    private Button btnCalcular;
    private TextView tvResultado;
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
        edtNumero = findViewById(R.id.txtNumero);
        btnCalcular = findViewById(R.id.btnCalcular);
        tvResultado = findViewById(R.id.tvResultado);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String numeroStr = edtNumero.getText().toString();

                if (numeroStr.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "El campo no puede estar vacío", Toast.LENGTH_SHORT).show();
                    tvResultado.setText("");
                } else {
                    try {
                        double numero = Double.parseDouble(numeroStr);

                        if (numero < 0) {
                            Toast.makeText(getApplicationContext(), "No se puede calcular la raíz cuadrada de un número negativo", Toast.LENGTH_SHORT).show();
                            tvResultado.setText("");
                        } else {
                            double raizCuadrada = Math.sqrt(numero);
                            DecimalFormat df = new DecimalFormat("#.##");
                            String resultadoFormateado = df.format(raizCuadrada);
                            tvResultado.setText("La raíz cuadrada es: " + resultadoFormateado);
                        }
                    } catch (NumberFormatException e) {
                        Toast.makeText(getApplicationContext(), "Entrada no válida, por favor ingrese un número", Toast.LENGTH_SHORT).show();
                        tvResultado.setText("");
                    }
                }
            }
        });

    }
}