package com.example.pt4_roger_ferr;

import android.content.Intent;
import android.os.Bundle;
import android.provider.AlarmClock;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnAlarma = findViewById(R.id.btnCrearAlarma);
        Button btnIntent2 = findViewById(R.id.btnIntent2);

        btnAlarma.setOnClickListener(v -> {
            int hour = 7;
            int minutes = 30;
            String message = "Despertar!";

            Intent intent = new Intent(AlarmClock.ACTION_SET_ALARM);
            intent.putExtra(AlarmClock.EXTRA_HOUR, hour);
            intent.putExtra(AlarmClock.EXTRA_MINUTES, minutes);
            intent.putExtra(AlarmClock.EXTRA_MESSAGE, message);
            startActivity(intent);

        });

        btnIntent2.setOnClickListener(v -> {
            Intent intent = new Intent(this, Intent2.class);
            startActivity(intent);
        });
        btnAlarma.setOnClickListener(v -> {
            Intent intent = new Intent(this, Activity_Main3.class);
            startActivity(intent);
        });

    }
}
