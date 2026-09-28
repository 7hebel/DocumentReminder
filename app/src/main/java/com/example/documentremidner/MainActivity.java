package com.example.documentremidner;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        TextView stat_ilosc_wszystkich_dokumentow_txt = findViewById(R.id.stat_ilosc_wszystkich_dokumentow_txt);
        TextView stat_ilosc_waznych_dokumentow = findViewById(R.id.stat_ilosc_waznych_dokumentow_txt);
        TextView stat_ilosc_wygasajacych_dokumentow_txt = findViewById(R.id.stat_ilosc_wygasajacych_dokumentow_txt);
        TextView stat_ilosc_niewaznych_dokumentow_txt = findViewById(R.id.stat_ilosc_niewaznych_dokumentow_txt);

    }
}