package com.example.mycalculatrice;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button btn0,btnpoint,btnegale,btn1,btn2,btn3,btn4,btn5,btn6,btn7,btn8,btn9,btnplus,btnmoins,
    btnproduit,btnpercent,btndivision,btnc,btnOff;
    TextView tv1,tv2;
    Boolean operation=false;
    double resultat;

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menuprincipale, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.Temperature) {
            Intent intent = new Intent(this, TemperatureActivity.class);
            startActivity(intent);
            return true;
        }
        if (id == R.id.Temps) {
            Intent intent = new Intent(this, activity_temps.class);
            startActivity(intent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }




    @SuppressLint("MissingInflatedId")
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
        tv1=findViewById(R.id.tv1);
        tv2=findViewById(R.id.tv2);

        btn0=findViewById(R.id.btn0);
        btn1=findViewById(R.id.btn1);
        btn2=findViewById(R.id.btn2);
        btn3=findViewById(R.id.btn3);
        btn4=findViewById(R.id.btn4);
        btn5=findViewById(R.id.btn5);
        btn6=findViewById(R.id.btn6);
        btn7=findViewById(R.id.btn7);
        btn8=findViewById(R.id.btn8);
        btn9=findViewById(R.id.btn9);

        btnpoint=findViewById(R.id.btnpoint);
        btnplus=findViewById(R.id.btnplus);
        btnmoins=findViewById(R.id.btnmoins);
        btnproduit=findViewById(R.id.btnproduit);
        btnpercent=findViewById(R.id.percent);
        btnegale=findViewById(R.id.btnegale);
        btndivision=findViewById(R.id.division);
        btnc=findViewById(R.id.c);
        btnOff=findViewById(R.id.off);




        btnplus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String message = tv1.getText().toString();
                tv2.setText(message+"+");
                operation =true;
                tv1.setText("");
            }
        });
        btnmoins.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String message = tv1.getText().toString();
                tv2.setText(message+"-");
                operation =true;
                tv1.setText("");
            }
        });
        btnproduit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String message = tv1.getText().toString();
                tv2.setText(message+"*");
                operation =true;
                tv1.setText("");
            }
        });
        btndivision.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String message = tv1.getText().toString();
                tv2.setText(message+"/");
                operation =true;
                tv1.setText("");
            }
        });
        btnpercent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String message = tv1.getText().toString();
                tv2.setText(message+"%");
                operation =true;
                tv1.setText("");
            }
        });



        btn0.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String temp=tv1.getText().toString();
                if(temp.equals("0")|| operation.equals(true)){
                    tv1.setText("0");
                    operation=false;}
                else {
                    tv1.setText(temp+"0");
                }

            }
        });
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String temp=tv1.getText().toString();
                if(temp.equals("0")|| operation.equals(true)){
                    tv1.setText("1");
                    operation=false;}
                else {
                    tv1.setText(temp+"1");
                }

            }
        });
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String temp=tv1.getText().toString();
                if(temp.equals("0")|| operation.equals(true)){
                    tv1.setText("2");
                    operation=false;}
                else {
                    tv1.setText(temp+"2");
                }

            }
        });
        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String temp=tv1.getText().toString();
                if(temp.equals("0")|| operation.equals(true)){
                    tv1.setText("3");
                    operation=false;}
                else {
                    tv1.setText(temp+"3");
                }

            }
        });
        btn4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String temp=tv1.getText().toString();
                if(temp.equals("0")|| operation.equals(true)){
                    tv1.setText("4");
                    operation=false;}
                else {
                    tv1.setText(temp+"4");
                }

            }
        });
        btn5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String temp=tv1.getText().toString();
                if(temp.equals("0")|| operation.equals(true)){
                    tv1.setText("5");
                    operation=false;}
                else {
                    tv1.setText(temp+"5");
                }

            }
        });
        btn6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String temp=tv1.getText().toString();
                if(temp.equals("0")|| operation.equals(true)){
                    tv1.setText("6");
                    operation=false;}
                else {
                    tv1.setText(temp+"6");
                }

            }
        });
        btn7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String temp=tv1.getText().toString();
                if(temp.equals("0")|| operation.equals(true)){
                    tv1.setText("7");
                    operation=false;}
                else {
                    tv1.setText(temp+"7");
                }

            }
        });
        btn8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String temp=tv1.getText().toString();
                if(temp.equals("0")|| operation.equals(true)){
                    tv1.setText("8");
                    operation=false;}
                else {
                    tv1.setText(temp+"8");
                }

            }
        });
        btn9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String temp=tv1.getText().toString();
                if(temp.equals("0")|| operation.equals(true)){
                    tv1.setText("9");
                    operation=false;}
                else {
                    tv1.setText(temp+"9");
                }

            }
        });


        btnegale.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String val1=tv2.getText().toString();
                int taille=tv2.length();
                String value = val1.substring(0,val1.length()-1);
                String operand=val1.substring(val1.length()-1,val1.length());
                switch (operand){
                    case "+":resultat=Double.parseDouble(value)+Double.parseDouble(tv1.getText().toString());break;
                    case "-":resultat=Double.parseDouble(value)-Double.parseDouble(tv1.getText().toString());break;
                    case "*":resultat=Double.parseDouble(value)*Double.parseDouble(tv1.getText().toString());break;
                    case "/":resultat=Double.parseDouble(value)/Double.parseDouble(tv1.getText().toString());break;
                    case "%":
                        resultat = Double.parseDouble(value) % Double.parseDouble(tv1.getText().toString());break;
                    default:resultat = Double.parseDouble(value) + Integer.parseInt(tv1.getText().toString());break;
                }
                String sommeResultat=String.valueOf(resultat);
                tv1.setText(sommeResultat);
            }
        });

        btnpoint.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String val = tv1.getText().toString();
                if (!val.contains(".")) {
                    tv1.setText(val + ".");
                }
            }
        });

        btnc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tv1.setText("0");
                tv2.setText("");
                resultat = 0;
                operation = false;
            }
        });

        btnOff.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });








    }
}