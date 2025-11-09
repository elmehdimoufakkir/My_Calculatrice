package com.example.mycalculatrice;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class TemperatureActivity extends AppCompatActivity {

    TextView inputDisplay, result;
    String currentInput = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_temperature);

        inputDisplay = findViewById(R.id.inputDisplay);
        result = findViewById(R.id.result);

        // Boutons chiffres
        int[] numberBtnIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
                R.id.btn4, R.id.btn5, R.id.btn6,
                R.id.btn7, R.id.btn8, R.id.btn9
        };

        View.OnClickListener numberClickListener = v -> {
            Button b = (Button) v;
            currentInput += b.getText().toString();
            inputDisplay.setText(currentInput);
        };

        for (int id : numberBtnIds) {
            findViewById(id).setOnClickListener(numberClickListener);
        }

        // Bouton point
        findViewById(R.id.btnDot).setOnClickListener(v -> {
            if (!currentInput.contains(".")) {
                currentInput += ".";
                inputDisplay.setText(currentInput);
            }
        });

        // Bouton C (clear)
        findViewById(R.id.btnClear).setOnClickListener(v -> {
            currentInput = "";
            inputDisplay.setText("0");
            result.setText("Résultat :");
        });

        // Conversion Celsius → Kelvin
        findViewById(R.id.btnCtoK).setOnClickListener(v -> {
            if (currentInput.isEmpty()) {
                Toast.makeText(this, "Entrer une température", Toast.LENGTH_SHORT).show();
                return;
            }
            double c = Double.parseDouble(currentInput);
            double k = c + 273.15;
            result.setText(String.format("%.2f °C = %.2f K", c, k));
        });

        // Conversion Kelvin → Celsius
        findViewById(R.id.btnKtoC).setOnClickListener(v -> {
            if (currentInput.isEmpty()) {
                Toast.makeText(this, "Entrer une température", Toast.LENGTH_SHORT).show();
                return;
            }
            double k = Double.parseDouble(currentInput);
            double c = k - 273.15;
            result.setText(String.format("%.2f K = %.2f °C", k, c));
        });
    }
}

