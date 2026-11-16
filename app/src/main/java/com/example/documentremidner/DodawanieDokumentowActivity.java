package com.example.documentremidner;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.documentremidner.database.AppDatabase;
import com.example.documentremidner.database.DokumentEntity;
import com.example.documentremidner.database.HistoriaDokumentuEntity;
import com.example.documentremidner.database.ZaplanowanePrzypomineniaEntity;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;




public class DodawanieDokumentowActivity extends AppCompatActivity {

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
        Button btnWroc = findViewById(R.id.btn_wroc);
        btnDodajDokument.setOnClickListener(e -> {
            if (nazwa.getText().toString().isBlank()) {
                Toast.makeText(this, "Nieprawdiłowa nazwa", Toast.LENGTH_SHORT).show();
                return;
            }

            if (opis.getText().toString().isBlank()) {
                Toast.makeText(this, "Nieprawdiłowy opis", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!isValidDate(dataWydania.getText().toString())) {
                Toast.makeText(this, "Nieprawdiłowa data wydania", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!isValidDate(dataWygasniecia.getText().toString())) {
                Toast.makeText(this, "Nieprawdiłowa data wygaśnięcia", Toast.LENGTH_SHORT).show();
                return;
            }

            java.util.concurrent.Executors.newSingleThreadExecutor().execute(() -> {
                AppDatabase database = AppDatabase.getInstance(this);

                // Nowy dokument w bazie
                long idDokumentu = database.dokumentDao().insert(new DokumentEntity(
                        nazwa.getText().toString(),
                        opis.getText().toString(),
                        spinner_kategoria.getSelectedItem().toString(),
                        LocalDate.parse(dataWydania.getText().toString(), this.formatter),
                        LocalDate.parse(dataWygasniecia.getText().toString(), this.formatter)
                ));

                // Nowe zaplanowane przypomnienie na 3 dni przed wygasnieciem
                database.zaplanowanePrzypomineniaDao().insert(new ZaplanowanePrzypomineniaEntity(
                        idDokumentu,
                        LocalDate.parse(dataWygasniecia.getText().toString(), this.formatter).minusDays(3)
                ));

                // Nowe wydarzenia w historii dokumentu
                database.historiaDokumentuDao().insert(new HistoriaDokumentuEntity(
                        idDokumentu, LocalDate.parse(dataWydania.getText().toString(), this.formatter), "Wydano dokument"
                ));
                database.historiaDokumentuDao().insert(new HistoriaDokumentuEntity(
                        idDokumentu, LocalDate.now(), "Utworzono dokument w aplikacji"
                ));

                finish();
            });


        });
        btnWroc.setOnClickListener(e->{
            finish();
        });

    }
}