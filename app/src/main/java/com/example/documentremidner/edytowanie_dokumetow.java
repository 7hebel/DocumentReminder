package com.example.documentremidner;

import android.os.Bundle;
import android.os.Looper;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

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
import java.time.format.ResolverStyle;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Objects;

public class edytowanie_dokumetow extends AppCompatActivity {

    Button btn_anuluj, btn_zatwierdz;
    EditText edt_nazwa, edt_opis, edt_dataWydania;
    Spinner spinner_kategoria;

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    public boolean isValidDate(String dateStr) {
        try {
            return LocalDate.parse(dateStr, this.formatter) != null;
        } catch (Exception e) { return false; }
    }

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
        spinner_kategoria = findViewById(R.id.kategorie);
        btn_zatwierdz = findViewById(R.id.btn_zatwierdz);
        btn_anuluj = findViewById(R.id.btn_anuluj);

        String[] kategorie = getResources().getStringArray(R.array.kategorie);
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_item, kategorie);
        spinner_kategoria.setAdapter(adapter);

        java.util.concurrent.Executors.newSingleThreadExecutor().execute(() -> {
            DokumentEntity dokument = database.dokumentDao().getDocument(dokumentId);
            edt_nazwa.setText(dokument.tytul);
            edt_opis.setText(dokument.opis);
            edt_dataWydania.setText(dokument.data_wydania.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            for(int i = 0; i < kategorie.length; i++){
                if(Objects.equals(kategorie[i], dokument.kategoria)) spinner_kategoria.setSelection(i);
            }
        });

        btn_zatwierdz.setOnClickListener(e -> {
            if (edt_nazwa.getText().toString().isBlank()) {
                Toast.makeText(this, "Nieprawdiłowa nazwa", Toast.LENGTH_SHORT).show();
                return;
            }

            if (edt_opis.getText().toString().isBlank()) {
                Toast.makeText(this, "Nieprawdiłowy opis", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!isValidDate(edt_dataWydania.getText().toString())) {
                Toast.makeText(this, "Nieprawdiłowa data wydania", Toast.LENGTH_SHORT).show();
                return;
            }


            java.util.concurrent.Executors.newSingleThreadExecutor().execute(() -> {
                Looper.prepare();

                DokumentEntity dokument = database.dokumentDao().getDocument(dokumentId);
                dokument.tytul = edt_nazwa.getText().toString();
                dokument.opis = edt_opis.getText().toString();
                dokument.data_wydania = LocalDate.parse(edt_dataWydania.getText().toString(), this.formatter);

                database.dokumentDao().update(dokument);

                database.historiaDokumentuDao().insert(new HistoriaDokumentuEntity(
                        dokumentId, LocalDate.now(), "Edytowano dokument"
                ));

                Toast.makeText(this, "Edytowano dokument", Toast.LENGTH_SHORT).show();
                finish();
            });
        });

        btn_anuluj.setOnClickListener(e->{
            finish();
        });


    }
}