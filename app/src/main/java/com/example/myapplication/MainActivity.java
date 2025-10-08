package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.viewmodel.CreationExtras;

public class MainActivity extends AppCompatActivity {
    private TextView numerPrania, odkurzaczStatus;
    private Button zatwierdz, wlacz;
    private EditText numerPraniaTekst;
    private Boolean odkurzaczWlaczony = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        numerPrania = findViewById(R.id.numer_prania);
        odkurzaczStatus = findViewById(R.id.odkurzacz_status);
        zatwierdz = findViewById(R.id.zatwierdz);
        wlacz = findViewById(R.id.odkurzacz_przycisk);
        numerPraniaTekst = findViewById(R.id.liczba_pran);
        zatwierdz.setOnClickListener(v ->{
            int liczba_pran_liczba = Integer.parseInt(String.valueOf(numerPraniaTekst.getText()));
            if(liczba_pran_liczba >= 1 && liczba_pran_liczba <= 12){
                numerPrania.setText("numer prania: " + liczba_pran_liczba);
            }else{
                Toast.makeText(this, "Podano zły numer prania", Toast.LENGTH_LONG).show();
            }
        });
        wlacz.setOnClickListener(v -> {
            if(!odkurzaczWlaczony){
                odkurzaczWlaczony = true;
                wlacz.setText(R.string.odkurzacz_przycisk_wylacz);
                odkurzaczStatus.setText(R.string.odkurzacz_wlaczony);
            }else{
                odkurzaczWlaczony = false;
                wlacz.setText(R.string.odkurzacz_przycisk_wlacz);
                odkurzaczStatus.setText(R.string.odkurzacz_wylaczony);
            }
        });
    }
}