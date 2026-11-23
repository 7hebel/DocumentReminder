package com.example.documentremidner;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.documentremidner.database.AppDatabase;
import com.example.documentremidner.database.DokumentEntity;
import com.example.documentremidner.database.HistoriaDokumentuEntity;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Objects;

public class edytowanie_dokumetow extends AppCompatActivity {

    Button btn_anuluj;
    EditText edt_nazwa, edt_opis, edt_dataWydania, edt_dataWygasniecia;
    Spinner spinner_kategoria;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edytowanie_dokumetow);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.edytowanie_dokumentu), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        AppDatabase database = AppDatabase.getInstance(this);
        long dokumentId = getIntent().getLongExtra("id", -1);
        if (dokumentId == -1) { finish(); };

        edt_nazwa = findViewById(R.id.nazwa);
        edt_opis = findViewById(R.id.opis);
        edt_dataWydania = findViewById(R.id.dataWydania);
        edt_dataWygasniecia = findViewById(R.id.dataWygasniecia);
        spinner_kategoria = findViewById(R.id.kategorie);

        String[] kategorie = getResources().getStringArray(R.array.kategorie);
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_item, kategorie);
        spinner_kategoria.setAdapter(adapter);

        java.util.concurrent.Executors.newSingleThreadExecutor().execute(() -> {
            DokumentEntity dokument = database.dokumentDao().getDocument(dokumentId);
            edt_nazwa.setText(dokument.tytul);
            edt_opis.setText(dokument.opis);
            edt_dataWydania.setText(dokument.data_wydania.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            edt_dataWygasniecia.setText(dokument.data_wygasniecia.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            for(int i = 0; i < kategorie.length; i++){
                if(Objects.equals(kategorie[i], dokument.kategoria)) spinner_kategoria.setSelection(i);
            }

        });

        btn_anuluj = findViewById(R.id.btn_anuluj);

        btn_anuluj.setOnClickListener(e->{
            finish();
        });


    }
}