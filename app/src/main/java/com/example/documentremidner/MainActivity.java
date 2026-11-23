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
import android.view.Gravity;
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

    DokumentAdapter wszystkie_dokumenty_adapter;
    DokumentAdapter dokumenty_wymagajace_uwagi_adapter;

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

        wszystkie_dokumenty_adapter = new DokumentAdapter(this);
        dokumenty_wymagajace_uwagi_adapter = new DokumentAdapter(this);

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
        super.onResume();

        AppDatabase database = AppDatabase.getInstance(this);

        java.util.concurrent.Executors.newSingleThreadExecutor().execute(() -> {

            LocalDate today = LocalDate.now();
            LocalDate zaTydzien = today.plusDays(7);

            DokumentDAO dao = database.dokumentDao();

            List<DokumentEntity> wszystkie = dao.getAll();
            List<DokumentEntity> wazne = dao.getDocuments_wazne(zaTydzien);
            List<DokumentEntity> wygasajace = dao.getDocuments_wygasajace(today, zaTydzien);
            List<DokumentEntity> przeterminowane = dao.getDocuments_przeterminowane(today);

            List<Integer> statusyWszystkich = new ArrayList<>();

            for (DokumentEntity d : wszystkie) {

                boolean jestPrzeterminowany = przeterminowane.stream()
                        .anyMatch(x -> x.id == d.id);

                boolean jestWygasajacy = wygasajace.stream()
                        .anyMatch(x -> x.id == d.id);

                if (jestPrzeterminowany) {
                    statusyWszystkich.add(2);
                } else if (jestWygasajacy) {
                    statusyWszystkich.add(1);
                } else {
                    statusyWszystkich.add(0);
                }
            }

            List<DokumentEntity> wymagajaceUwagi = new ArrayList<>();
            List<Integer> statusyUwagi = new ArrayList<>();

            for (DokumentEntity d : wygasajace) {
                wymagajaceUwagi.add(d);
                statusyUwagi.add(1);
            }

            for (DokumentEntity d : przeterminowane) {
                wymagajaceUwagi.add(d);
                statusyUwagi.add(2);
            }

            runOnUiThread(() -> {

                stat_ilosc_wszystkich_dokumentow_txt.setText(String.valueOf(wszystkie.size()));
                stat_ilosc_waznych_dokumentow.setText(String.valueOf(wazne.size()));
                stat_ilosc_wygasajacych_dokumentow_txt.setText(String.valueOf(wygasajace.size()));
                stat_ilosc_niewaznych_dokumentow_txt.setText(String.valueOf(przeterminowane.size()));

                wszystkie_dokumenty_adapter.setDokumenty(wszystkie, statusyWszystkich);

                dokumenty_wymagajace_uwagi_adapter.setDokumenty(
                        wymagajaceUwagi,
                        statusyUwagi
                );
            });
        });
    }
    protected LinearLayout komponentDokumentu(DokumentEntity dokument, int status) {

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.HORIZONTAL);
        layout.setGravity(Gravity.CENTER_VERTICAL);

        layout.setPadding(16, 12, 16, 12);

        layout.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));

        TextView txt_nazwa = new TextView(this);
        txt_nazwa.setText(dokument.tytul);

        txt_nazwa.setLayoutParams(new LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1
        ));

        TextView txt_status = new TextView(this);

        switch (status) {
            case 0:
                txt_status.setText("(ważny)");
                txt_status.setTextColor(getResources().getColor(R.color.textDokumentWazny));
                break;

            case 1:
                txt_status.setText("(wygasający)");
                txt_status.setTextColor(getResources().getColor(R.color.textDokumentWygasajacy));
                break;

            case 2:
                txt_status.setText("(nieważny)");
                txt_status.setTextColor(getResources().getColor(R.color.textDokumentPrzeterminowany));
                break;
        }

        TextView txt_znak_prawo = new TextView(this);
        txt_znak_prawo.setText(" > ");

        layout.addView(txt_nazwa);
        layout.addView(txt_status);
        layout.addView(txt_znak_prawo);

        return layout;
    }
}