package com.example.documentremidner;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class edytowanie_dokumetow extends AppCompatActivity {

    Button btn_anuluj;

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
        btn_anuluj = findViewById(R.id.btn_anuluj);

        btn_anuluj.setOnClickListener(e->{
            finish();
        });
    }
}