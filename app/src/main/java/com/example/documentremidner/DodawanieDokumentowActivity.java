package com.example.documentremidner;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DodawanieDokumentowActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.dodawanie_dokumentow);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.dodawanie_dokumentu), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Spinner spinner_kategoria = findViewById(R.id.kategorie);
        String[] kategorie = getResources().getStringArray(R.array.kategorie);
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_item, kategorie);
        spinner_kategoria.setAdapter(adapter);

        EditText nazwa = findViewById(R.id.nazwa);
        EditText opis = findViewById(R.id.opis);
        EditText dataWydania = findViewById(R.id.dataWydania);
        EditText dataWygasniecia = findViewById(R.id.dataWygasniecia);

        Button btnDodajDokument = findViewById(R.id.btn_dodaj_dokument);

        btnDodajDokument.setOnClickListener(e -> {

        });

    }
}