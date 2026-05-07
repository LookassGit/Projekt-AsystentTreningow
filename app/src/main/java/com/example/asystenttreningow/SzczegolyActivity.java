package com.example.asystenttreningow;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class SzczegolyActivity extends AppCompatActivity {

    private TextView timer, nazwaCwiczenia, opisCwiczenia;
    private Button startBtn, resetBtn, powrotBtn;
    private int time = 60;
    private int indexCwiczenia;
    private Cwiczenie cwiczenie;
    private CountDownTimer countDownTimer;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_szczegoly);

        timer = findViewById(R.id.timer);
        nazwaCwiczenia = findViewById(R.id.NazwaCwiczenia);
        opisCwiczenia = findViewById(R.id.OpisCwiczenia);
        startBtn = findViewById(R.id.StartBtn);
        resetBtn = findViewById(R.id.ResetBtn);
        powrotBtn = findViewById(R.id.powrotBtn);

        timer.setText(String.valueOf(time));

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        indexCwiczenia = getIntent().getIntExtra("INDEX",0);
        cwiczenie = RepozytoriumCwiczen.zwrocCwiczenia().get(indexCwiczenia);
        nazwaCwiczenia.setText(cwiczenie.getNazwa());
        opisCwiczenia.setText(cwiczenie.getOpis());

        startBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startBtn.setEnabled(false);
                countDownTimer = new CountDownTimer(time * 1000, 1000){
                    @Override
                    public void onTick(long millisUntilFinished) {
                        int sekundy = (int) millisUntilFinished / 1000;
                        timer.setText(String.valueOf(sekundy));
                    }
                    @Override
                    public void onFinish(){
                        timer.setText("0");
                        startBtn.setEnabled(true);
                    }
                }.start();
            }
        });
        resetBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(countDownTimer != null){
                    countDownTimer.cancel();
                }
                startBtn.setEnabled(true);
                time = 60;
                timer.setText(String.valueOf(time));
            }
        });
        powrotBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}