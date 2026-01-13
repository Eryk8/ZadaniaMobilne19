package com.example.walidacjaweekend;

import android.os.Bundle;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class MainActivity extends AppCompatActivity {
    private Button btn;
    private TextView info;
    private DatePicker datepicker;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btn = findViewById(R.id.btn);
        info = findViewById(R.id.info);
        datepicker = findViewById(R.id.datepicker);

        btn.setOnClickListener(v->{
            weekend();
        });
    }
    private void weekend() {

        int day = datepicker.getDayOfMonth();
        int month = datepicker.getMonth();
        int year = datepicker.getYear();

        LocalDate wybranaData = LocalDate.of(year, month + 1, day);
        DayOfWeek dzien = wybranaData.getDayOfWeek();

        if (dzien == DayOfWeek.SATURDAY || dzien == DayOfWeek.SUNDAY) {
            info.setText("W trakcie weekendu nie przyjmujemy rezerwacji!");
        }else{
            info.setText("rezerwacji!");
        }
    }

}