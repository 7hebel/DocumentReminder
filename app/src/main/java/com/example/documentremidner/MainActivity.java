package com.example.documentremidner;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.documentremidner.database.AppDatabase;
import com.example.documentremidner.database.DokumentDAO;
import com.example.documentremidner.database.DokumentEntity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    TextView stat_ilosc_wszystkich_dokumentow_txt;
    TextView stat_ilosc_waznych_dokumentow;
    TextView stat_ilosc_wygasajacych_dokumentow_txt;
    TextView stat_ilosc_niewaznych_dokumentow_txt;

    ListView sekcja_wszystkie_dokumenty;
    ListView sekcja_dokumenty_wymagajace_uwagi;

    ArrayAdapter<DokumentEntity> wszystkie_dokumenty_adapter;
    ArrayAdapter<DokumentEntity> dokumenty_wymagajace_uwagi_adapter;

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


        stat_ilosc_wszystkich_dokumentow_txt = findViewById(R.id.stat_ilosc_wszystkich_dokumentow_txt);
        stat_ilosc_waznych_dokumentow = findViewById(R.id.stat_ilosc_waznych_dokumentow_txt);
        stat_ilosc_wygasajacych_dokumentow_txt = findViewById(R.id.stat_ilosc_wygasajacych_dokumentow_txt);
        stat_ilosc_niewaznych_dokumentow_txt = findViewById(R.id.stat_ilosc_niewaznych_dokumentow_txt);

        Button btn_dodaj_dokument = findViewById(R.id.btn_dodaj_dokument);

        sekcja_wszystkie_dokumenty = findViewById(R.id.sekcja_wszystkie_dokumenty);
        sekcja_dokumenty_wymagajace_uwagi = findViewById(R.id.sekcja_dokumenty_wymagajace_uwagi);

        wszystkie_dokumenty_adapter = new ArrayAdapter<>(this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item);
        dokumenty_wymagajace_uwagi_adapter = new ArrayAdapter<>(this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item);

        sekcja_dokumenty_wymagajace_uwagi.setAdapter(dokumenty_wymagajace_uwagi_adapter);
        sekcja_wszystkie_dokumenty.setAdapter(wszystkie_dokumenty_adapter);

        btn_dodaj_dokument.setOnClickListener(e->{
            Intent i = new Intent(MainActivity.this, DodawanieDokumentowActivity.class);
            startActivity(i);
        });

        sekcja_wszystkie_dokumenty.setOnItemClickListener((parent, view, position, id) -> {
            DokumentEntity kliknietyDokument = wszystkie_dokumenty_adapter.getItem(position);
            if (kliknietyDokument != null) {
                Intent intent = new Intent(this, SzczegolyDokumentu.class);
                intent.putExtra("id", kliknietyDokument.id);
                startActivity(intent);
            }
        });
        sekcja_dokumenty_wymagajace_uwagi.setOnItemClickListener((parent, view, position, id) -> {
            DokumentEntity kliknietyDokument = dokumenty_wymagajace_uwagi_adapter.getItem(position);
            if (kliknietyDokument != null) {
                Intent intent = new Intent(this, SzczegolyDokumentu.class);
                intent.putExtra("id", kliknietyDokument.id);
                startActivity(intent);
            }
        });


    }

    @Override
    protected void onResume() {
        // odświeżanie danych po powrocie z innego Activity
        super.onResume();
        AppDatabase database = AppDatabase.getInstance(this);

        java.util.concurrent.Executors.newSingleThreadExecutor().execute(() -> {
            LocalDate today = LocalDate.now();
            LocalDate zaTydzien = today.plusDays(7);
            DokumentDAO dao = AppDatabase.getInstance(this).dokumentDao();

            List<DokumentEntity> wszystkieDokumenty = dao.getAll();
            List<DokumentEntity> wazneDokumenty = dao.getDocuments_wazne(zaTydzien);
            List<DokumentEntity> wygasajaceDokumenty = dao.getDocuments_wygasajace(today, zaTydzien);
            List<DokumentEntity> przeterminowaneDokumenty = dao.getDocuments_przeterminowane(today);

            runOnUiThread(() -> {
                stat_ilosc_wszystkich_dokumentow_txt.setText(String.valueOf(wszystkieDokumenty != null ? wszystkieDokumenty.size() : 0));
                stat_ilosc_waznych_dokumentow.setText(String.valueOf(wazneDokumenty != null ? wazneDokumenty.size() : 0));
                stat_ilosc_wygasajacych_dokumentow_txt.setText(String.valueOf(wygasajaceDokumenty != null ? wygasajaceDokumenty.size() : 0));
                stat_ilosc_niewaznych_dokumentow_txt.setText(String.valueOf(przeterminowaneDokumenty != null ? przeterminowaneDokumenty.size() : 0));
            });
        });

        java.util.concurrent.Executors.newSingleThreadExecutor().execute(() -> {
            runOnUiThread(() -> {
                wszystkie_dokumenty_adapter.clear();
                dokumenty_wymagajace_uwagi_adapter.clear();
            });

            database.dokumentDao().getAll().forEach((DokumentEntity d) -> {
                runOnUiThread(() -> {
                    wszystkie_dokumenty_adapter.add(d);
                });
            });

            LocalDate today = LocalDate.now();
            LocalDate zaTydzien = today.plusDays(7);
            database.dokumentDao().getDocuments_wygasajace(today, zaTydzien).forEach((DokumentEntity d) -> {
                runOnUiThread(() -> {
                    dokumenty_wymagajace_uwagi_adapter.add(d);
                });
            });
            database.dokumentDao().getDocuments_przeterminowane(today).forEach((DokumentEntity d) -> {
                runOnUiThread(() -> {
                    dokumenty_wymagajace_uwagi_adapter.add(d);
                });
            });
        });
    }




    protected LinearLayout komponentDokumentu() {
        // TODO: przyjmować dane dokumentu jako parametr i ustawić wartości
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.HORIZONTAL);
        layout.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));


        TextView txt_nazwa = new TextView(this);
        txt_nazwa.setText("Nazwa testowa");

        TextView txt_status = new TextView(this);
        int status = 0; // TODO: tymaczasowa, później brać status dokumentu
        Resources res = getResources();

        switch (status) {
            case 0:
                txt_status.setText("(ważny)");
                txt_status.setTextColor(res.getColor(R.color.textDokumentWazny));
                break;
            case 1:
                txt_status.setText("(wygasający)");
                txt_status.setTextColor(res.getColor(R.color.textDokumentWygasajacy));
                break;
            case 2:
                txt_status.setText("(nieważny)");
                txt_status.setTextColor(res.getColor(R.color.textDokumentPrzeterminowany));
                break;
        }

        TextView txt_znak_prawo = new TextView(this);
        txt_znak_prawo.setText(">");

        layout.addView(txt_nazwa);
        layout.addView(txt_status);
        layout.addView(txt_znak_prawo);

        return layout;
    }
}