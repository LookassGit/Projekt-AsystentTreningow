package com.example.asystenttreningow;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ArrayList<Cwiczenie> cwiczenia;
    private ListView listViewCwiczenia;
    private Button dodajCwiczeniebtn;
    private EditText nazwaInput, opisInput;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        listViewCwiczenia = findViewById(R.id.listViewCwiczenia);
        dodajCwiczeniebtn = findViewById(R.id.dodajCwiczenieBtn);
        nazwaInput = findViewById(R.id.nazwaInput);
        opisInput = findViewById(R.id.opisInput);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}