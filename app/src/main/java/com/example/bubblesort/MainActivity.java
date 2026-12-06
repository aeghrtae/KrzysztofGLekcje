package com.example.bubblesort;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText etLiczby;
    private TextView wynik;
    private TextView blad;
    private Button btnSortuj;
    private Button btnWyczysc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etLiczby = findViewById(R.id.etLiczby);
        wynik = findViewById(R.id.wynik);
        blad = findViewById(R.id.blad);
        btnSortuj = findViewById(R.id.btnSortuj);
        btnWyczysc = findViewById(R.id.btnWyczysc);

        btnSortuj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                obsluzSortowanie();
            }
        });

        btnWyczysc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etLiczby.setText("");
                wynik.setText("");
                blad.setText("");
            }
        });
    }

    private void obsluzSortowanie() {
        wynik.setText("");
        blad.setText("");

        String tekst = etLiczby.getText().toString().trim();


        if (tekst.isEmpty()) {
            blad.setText("Błąd: pole jest puste. Wpisz 10 liczb całkowitych.");
            return;
        }


        String[] czesci = tekst.split("[,\\s]+");


        if (czesci.length != 10) {
            blad.setText("Błąd: podano " + czesci.length
                    + " wartości, a wymagane jest dokładnie 10.");
            return;
        }


        int[] tab = new int[10];
        for (int i = 0; i < 10; i++) {
            try {
                tab[i] = Integer.parseInt(czesci[i]);
            } catch (NumberFormatException e) {
                blad.setText("Błąd: \"" + czesci[i]
                        + "\" nie jest poprawną liczbą całkowitą.");
                return;
            }
        }


        sortuj(tab);


        StringBuilder sb = new StringBuilder("Wynik: ");
        for (int i = 0; i < tab.length; i++) {
            sb.append(tab[i]);
            if (i < tab.length - 1) {
                sb.append(", ");
            }
        }
        wynik.setText(sb.toString());
    }


    private void sortuj(int[] tab) {
        int pomocnicza;
        for (int i = 0; i < tab.length - 1; i++) {
            for (int j = 0; j < tab.length - 1 - i; j++) {
                if (tab[j] < tab[j + 1]) {
                    pomocnicza = tab[j];
                    tab[j] = tab[j + 1];
                    tab[j + 1] = pomocnicza;
                }
            }
        }
    }
}