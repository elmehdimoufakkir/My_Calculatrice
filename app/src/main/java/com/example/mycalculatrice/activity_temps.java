package com.example.mycalculatrice;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class activity_temps extends AppCompatActivity {

    TextView inputDisplay, result;
    String currentInput = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_temps);

        inputDisplay = findViewById(R.id.inputDisplay);
        result = findViewById(R.id.result);

        // --- Boutons de chiffres ---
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

        // --- Bouton point ---
        findViewById(R.id.btnDot).setOnClickListener(v -> {
            if (!currentInput.contains(".")) {
                currentInput += ".";
                inputDisplay.setText(currentInput);
            }
        });

        // --- Bouton C (clear) ---
        findViewById(R.id.btnClear).setOnClickListener(v -> {
            currentInput = "";
            inputDisplay.setText("0");
            result.setText("Résultat :");
        });

        // --- Conversion Secondes → Minutes ---
        findViewById(R.id.btnSecToMin).setOnClickListener(v -> {
            if (currentInput.isEmpty()) {
                Toast.makeText(this, "Entrer une valeur", Toast.LENGTH_SHORT).show();
                return;
            }
            double s = Double.parseDouble(currentInput);
            double m = s / 60.0;
            result.setText(String.format("%.2f s = %.2f min", s, m));
        });

        // --- Conversion Minutes → Secondes ---
        findViewById(R.id.btnMinToSec).setOnClickListener(v -> {
            if (currentInput.isEmpty()) {
                Toast.makeText(this, "Entrer une valeur", Toast.LENGTH_SHORT).show();
                return;
            }
            double m = Double.parseDouble(currentInput);
            double s = m * 60.0;
            result.setText(String.format("%.2f min = %.2f s", m, s));
        });

        // --- Conversion Minutes → Heures ---
        findViewById(R.id.btnMinToHour).setOnClickListener(v -> {
            if (currentInput.isEmpty()) {
                Toast.makeText(this, "Entrer une valeur", Toast.LENGTH_SHORT).show();
                return;
            }
            double m = Double.parseDouble(currentInput);
            double h = m / 60.0;
            result.setText(String.format("%.2f min = %.2f h", m, h));
        });

        // --- Conversion Heures → Minutes ---
        findViewById(R.id.btnHourToMin).setOnClickListener(v -> {
            if (currentInput.isEmpty()) {
                Toast.makeText(this, "Entrer une valeur", Toast.LENGTH_SHORT).show();
                return;
            }
            double h = Double.parseDouble(currentInput);
            double m = h * 60.0;
            result.setText(String.format("%.2f h = %.2f min", h, m));
        });
    }
}
