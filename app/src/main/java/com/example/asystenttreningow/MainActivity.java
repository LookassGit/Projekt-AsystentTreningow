package com.example.asystenttreningow;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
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
    private Button dodajCwiczenieBtn;
    private EditText nazwaInput, opisInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        listViewCwiczenia = findViewById(R.id.listViewCwiczenia);
        dodajCwiczenieBtn = findViewById(R.id.dodajCwiczenieBtn);
        nazwaInput = findViewById(R.id.nazwaInput);
        opisInput = findViewById(R.id.opisInput);

        cwiczenia = RepozytoriumCwiczen.zwrocCwiczenia();

        ArrayAdapter<Cwiczenie> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                cwiczenia
        );
        listViewCwiczenia.setAdapter(adapter);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dodajCwiczenieBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nazwa = nazwaInput.getText().toString();
                String opis = opisInput.getText().toString();

                RepozytoriumCwiczen.dodajCwiczenie(new Cwiczenie(nazwa, opis));

                adapter.notifyDataSetChanged();
                nazwaInput.setText("");
                opisInput.setText("");
            }
        });

        listViewCwiczenia.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                RepozytoriumCwiczen.usunCwiczenie(position);

                adapter.notifyDataSetChanged();
                return true;
            }
        });

        listViewCwiczenia.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                view.setBackgroundColor(Color.GRAY);

                Intent intent = new Intent(MainActivity.this, SzczegolyActivity.class);
                intent.putExtra("INDEX", position);

                startActivity(intent);
            }
        });
    }
}