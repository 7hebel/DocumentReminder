package com.example.documentremidner;

import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.ColorInt;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SzczegolyDokumentu extends AppCompatActivity {
    Button odnow, status, edytuj, usun, wroc, kategoria;
    TextView opis, historia, nazwaDokumentu;
    EditText dataWydania, dataWygasniecia;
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

            String m_Text = "";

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

        uzupelnijDane();

        odnow.setOnClickListener(e->{
        
        });
    }
    String[] historiaTablica = {"Wydano dokument - 20/01/2026", "Edytowano dokument - 20/01/2026", "Odnowiono dokument - 20/01/2026"};

    //Todo: Dodać parametry wejściowe dla funkcji z bazy danych
    void uzupelnijDane() {
        status.setText("Aktywne");
        //status.setBackgroundColor();

        opis.setText("Opis dokumentu");

        dataWydania.setText("12/10/2026");

        dataWygasniecia.setText("12/12/2026");

        String infoHistoria = "";
        for(int i = 0; i < historiaTablica.length; i++){
            infoHistoria += "• " + historiaTablica[i] + "\n";
        }
        historia.setText(infoHistoria);

    };



}