package com.example.godzinaotwarcia;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.TimePicker;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.time.LocalTime;

public class MainActivity extends AppCompatActivity {

    private TimePicker timepicker;
    private Button btn;
    private TextView info;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        timepicker = findViewById(R.id.timepicker);
        btn = findViewById(R.id.btn);
        info = findViewById(R.id.info);

        btn.setOnClickListener(v->{
            sprawdzenie();
        });
    }
    private void sprawdzenie(){
        LocalTime  godzinaOtwarcia = LocalTime.of(8,0);
        LocalTime  godzinaZamkniecia = LocalTime.of(16,0);
        int hour = timepicker.getHour();
        int minute = timepicker.getMinute();

        LocalTime wybranaGodzina = LocalTime.of(hour, minute);

        if(wybranaGodzina.isAfter(godzinaOtwarcia) &&  wybranaGodzina.isBefore(godzinaZamkniecia)){
            info.setText("Otwarte, zapraszamy!");
        }else{
            info.setText("Zamknięte!!");
        }

    }
}