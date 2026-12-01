package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.ColorUtils;

public class MainActivity extends AppCompatActivity {

    LinearLayout idPanel;
    TextView napisGlowny;
    TextView aktualnaWartosc;
    Button btnDodaj10;
    Button btnOdejmij10;
    SeekBar seek;
    RadioGroup radioGroupBtn;
    View kwadrat ;

    int aktualnyProcent = 100;
    int kolorTlaPanelu = Color.parseColor("#5A306B");
    int kolorTekstu = Color.WHITE;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        idPanel = findViewById(R.id.idpanel);
        napisGlowny = findViewById(R.id.NapisGlowny);
        aktualnaWartosc = findViewById(R.id.AktualnaWartosc);
        btnDodaj10 = findViewById(R.id.dodaj10);
        btnOdejmij10 = findViewById(R.id.odejmij10);
        seek = findViewById(R.id.seek);
        radioGroupBtn = findViewById(R.id.radiogroupbtn);
        kwadrat = findViewById(R.id.viewKw);
        btnDodaj10.setEnabled(aktualnyProcent < 100);
        btnOdejmij10.setEnabled(aktualnyProcent > 0);


        if (radioGroupBtn.getCheckedRadioButtonId() == -1) {
            radioGroupBtn.check(R.id.calyPanel);
        }

        btnDodaj10.setOnClickListener(v -> {
            aktualnyProcent = Math.min(100, aktualnyProcent + 10);
            kwadrat.setAlpha(aktualnyProcent / 100f );
            btnDodaj10.setEnabled(aktualnyProcent < 100);
            btnOdejmij10.setEnabled(aktualnyProcent > 0);

        });

        btnOdejmij10.setOnClickListener(v -> {
            aktualnyProcent = Math.max(0, aktualnyProcent - 10);
            kwadrat.setAlpha(aktualnyProcent / 100f);
            btnDodaj10.setEnabled(aktualnyProcent < 100);
            btnOdejmij10.setEnabled(aktualnyProcent > 0);
        });

        seek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    aktualnyProcent = progress;
                    aktualizujWidok();
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        radioGroupBtn.setOnCheckedChangeListener((group, checkedId) -> {
            przywrocPelneKrycie();
            aktualizujWidok();
        });

        aktualizujWidok();
    }

    private void przywrocPelneKrycie() {
        idPanel.setAlpha(1.0f);
        idPanel.setBackgroundColor(kolorTlaPanelu);
        napisGlowny.setTextColor(kolorTekstu);
        aktualnaWartosc.setTextColor(kolorTekstu);
    }

    private void aktualizujWidok() {
        napisGlowny.setText("Przezroczystość : " + aktualnyProcent + "%");
        aktualnaWartosc.setText("Aktualna wartosc: " + aktualnyProcent + "%");


        int alpha255 = Math.round((aktualnyProcent / 100f) * 255);
        float alphaFloat = aktualnyProcent / 100f;

        int wybranaOpcja = radioGroupBtn.getCheckedRadioButtonId();

        if (wybranaOpcja == R.id.tlo) {
            int kolorTlaZAlpha = ColorUtils.setAlphaComponent(kolorTlaPanelu, alpha255);
            idPanel.setBackgroundColor(kolorTlaZAlpha);
        } else if (wybranaOpcja == R.id.tekst) {
            int kolorTekstuZAlpha = ColorUtils.setAlphaComponent(kolorTekstu, alpha255);
            napisGlowny.setTextColor(kolorTekstuZAlpha);
            aktualnaWartosc.setTextColor(kolorTekstuZAlpha);
        } else if (wybranaOpcja == R.id.calyPanel) {
            idPanel.setAlpha(alphaFloat);
        }
    }
}