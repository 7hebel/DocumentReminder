package com.example.documentremidner;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.ColorInt;
import androidx.appcompat.app.AlertDialog;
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

public class SzczegolyDokumentu extends AppCompatActivity {
    Button odnow, status, edytuj, usun, wroc, kategoria;
    TextView opis, historia, nazwaDokumentu;
    EditText dataWydania, dataWygasniecia;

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
        setContentView(R.layout.activity_szczegoly_dokumentu);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });


        long dokumentId = getIntent().getLongExtra("id", -1);
        if (dokumentId == -1) { finish(); };

        odnow = findViewById(R.id.odnow);
        edytuj = findViewById(R.id.edytuj);
        usun = findViewById(R.id.usun);
        wroc = findViewById(R.id.wroc);
        kategoria = findViewById(R.id.kategoriaDokumentu);
        status = findViewById(R.id.statusDokumentu);
        opis = findViewById(R.id.opis);
        dataWydania = findViewById(R.id.wydanie);
        dataWygasniecia = findViewById(R.id.wygasniecie);
        historia = findViewById(R.id.historiaDokumentu);
        nazwaDokumentu = findViewById(R.id.nazwaDokumentu);

        AppDatabase database = AppDatabase.getInstance(this);
        java.util.concurrent.Executors.newSingleThreadExecutor().execute(() -> {
            DokumentEntity dokument = database.dokumentDao().getDocument(dokumentId);
            kategoria.setText(dokument.kategoria);
            opis.setText(dokument.opis);
            dataWygasniecia.setText(dokument.data_wygasniecia.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            dataWydania.setText(dokument.data_wydania.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            nazwaDokumentu.setText(dokument.tytul);

            long dniDoWygasniecia = ChronoUnit.DAYS.between(LocalDate.now(), dokument.data_wygasniecia);

            if (dniDoWygasniecia < 0) {
                status.setText("Nieważny");
                status.setBackgroundColor(getColor(R.color.textDokumentPrzeterminowany));

            } else if (dniDoWygasniecia <= 7) {
                status.setText("Wygasa");
                status.setBackgroundColor(getColor(R.color.textDokumentWygasajacy));
            } else {
                status.setText("Ważny");
                status.setBackgroundColor(getColor(R.color.textDokumentWazny));
            }

            List<HistoriaDokumentuEntity> historiaDokumentu = database.historiaDokumentuDao().getByDokumentId(dokumentId);

            StringBuilder tresc_historii = new StringBuilder();
            for (HistoriaDokumentuEntity h: historiaDokumentu) {
                tresc_historii.append("- ").append(h.dataZmiany.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))).append(" - ").append(h.trescZmiany).append("\n");
            }
            historia.setText(tresc_historii);
        });

        odnow.setOnClickListener(e->{
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Podaj nową date wygaśnięcia:");

            final EditText input = new EditText(this);
            input.setInputType(InputType.TYPE_CLASS_TEXT);
            input.setHint("dd/mm/YYYY");
            builder.setView(input);
            builder.setPositiveButton("Dodaj", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {

                    String nowaData = input.getText().toString();
                    if (!isValidDate(nowaData)) {
                        Toast.makeText(e.getContext(), "Nieprawdiłowa data wygaśnięcia", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    dataWygasniecia.setText(nowaData);

                    java.util.concurrent.Executors.newSingleThreadExecutor().execute(() -> {
                        Looper.prepare();
                        DokumentEntity dokument = database.dokumentDao().getDocument(dokumentId);
                        dokument.data_wygasniecia = LocalDate.parse(dataWygasniecia.getText().toString(), formatter);
                        database.dokumentDao().update(dokument);

                        database.historiaDokumentuDao().insert(new HistoriaDokumentuEntity(
                            dokumentId, LocalDate.now(), "Odnowiono dokument do: " + dataWygasniecia.getText().toString()
                        ));

                        Toast.makeText(e.getContext(), "Odnowiono dokument", Toast.LENGTH_SHORT).show();
                    });


                }
            });
            builder.setNegativeButton("Wróć", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    dialog.cancel();
                }
            });

            builder.show();

        });
        wroc.setOnClickListener(e->{finish();});
        edytuj.setOnClickListener(e->{
            Intent intent = new Intent(this, edytowanie_dokumetow.class);
            intent.putExtra("id", dokumentId);
            startActivity(intent);
        });
            wroc.setOnClickListener(e->{finish();});
            edytuj.setOnClickListener(e->{
                Intent intent = new Intent(this, edytowanie_dokumetow.class);
                intent.putExtra("id", dokumentId);
                startActivity(intent);
            });
            usun.setOnClickListener(e->{
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setTitle("Czy na pewno usunąć dokument?");
                builder.setPositiveButton("Tak", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        //usun sms
                        java.util.concurrent.Executors.newSingleThreadExecutor().execute(() -> {
                            DokumentEntity dokument = database.dokumentDao().getDocument(dokumentId);
                            database.dokumentDao().delete(dokument);
                            finish();
                        });
                    }
                });
                builder.setNegativeButton("Nie", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.cancel();
                    }
                });

                builder.show();
            });
        }


    @Override
    protected void onResume() {
        super.onResume();

        long dokumentId = getIntent().getLongExtra("id", -1);
        if (dokumentId == -1) { finish(); };

        odnow = findViewById(R.id.odnow);
        edytuj = findViewById(R.id.edytuj);
        usun = findViewById(R.id.usun);
        wroc = findViewById(R.id.wroc);
        kategoria = findViewById(R.id.kategoriaDokumentu);
        status = findViewById(R.id.statusDokumentu);
        opis = findViewById(R.id.opis);
        dataWydania = findViewById(R.id.wydanie);
        dataWygasniecia = findViewById(R.id.wygasniecie);
        historia = findViewById(R.id.historiaDokumentu);
        nazwaDokumentu = findViewById(R.id.nazwaDokumentu);

        AppDatabase database = AppDatabase.getInstance(this);
        java.util.concurrent.Executors.newSingleThreadExecutor().execute(() -> {
            DokumentEntity dokument = database.dokumentDao().getDocument(dokumentId);
            runOnUiThread(() -> {
                kategoria.setText(dokument.kategoria);
                opis.setText(dokument.opis);
                dataWygasniecia.setText(dokument.data_wygasniecia.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                dataWydania.setText(dokument.data_wydania.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                nazwaDokumentu.setText(dokument.tytul);

                long dniDoWygasniecia = ChronoUnit.DAYS.between(LocalDate.now(), dokument.data_wygasniecia);

                if (dniDoWygasniecia < 0) {
                    status.setText("Nieważny");
                    status.setBackgroundColor(getColor(R.color.textDokumentPrzeterminowany));

                } else if (dniDoWygasniecia <= 7) {
                    status.setText("Wygasa");
                    status.setBackgroundColor(getColor(R.color.textDokumentWygasajacy));
                } else {
                    status.setText("Ważny");
                    status.setBackgroundColor(getColor(R.color.textDokumentWazny));
                }
            });

            List<HistoriaDokumentuEntity> historiaDokumentu = database.historiaDokumentuDao().getByDokumentId(dokumentId);

            runOnUiThread(() -> {
                StringBuilder tresc_historii = new StringBuilder();
                for (HistoriaDokumentuEntity h: historiaDokumentu) {
                    tresc_historii.append("- ").append(h.dataZmiany.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))).append(" - ").append(h.trescZmiany).append("\n");
                }
                historia.setText(tresc_historii);
            });
        });

    };

    }




