package com.example.pt4_roger_ferr;

import android.content.Intent;
import android.os.Bundle;
import android.provider.AlarmClock;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Calendar;

public class Activity_Main3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity3_main);

        EditText editHora = findViewById(R.id.editHora);
        EditText editMinuts = findViewById(R.id.editMinuts);
        EditText editMissatge = findViewById(R.id.editMissatge);
        Button btnCrear = findViewById(R.id.btnCrearAlarmaFinal);

        CheckBox dl = findViewById(R.id.dilluns);
        CheckBox dt = findViewById(R.id.dimarts);
        CheckBox dc = findViewById(R.id.dimecres);
        CheckBox dj = findViewById(R.id.dijous);
        CheckBox dv = findViewById(R.id.divendres);
        CheckBox ds = findViewById(R.id.dissabte);
        CheckBox dg = findViewById(R.id.diumenge);

        btnCrear.setOnClickListener(v -> {
            String strHora = editHora.getText().toString().trim();
            String strMin = editMinuts.getText().toString().trim();
            String missatge = editMissatge.getText().toString().trim();

            if (strHora.isEmpty() || strMin.isEmpty() || missatge.isEmpty()) {
                Toast.makeText(this, "Omple tots els camps", Toast.LENGTH_SHORT).show();
                return;
            }

            int hora, minuts;
            try {
                hora = Integer.parseInt(strHora);
                minuts = Integer.parseInt(strMin);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Introdueix valors numèrics vàlids", Toast.LENGTH_SHORT).show();
                return;
            }

            if (hora < 0 || hora > 23 || minuts < 0 || minuts > 59) {
                Toast.makeText(this, "Hora o minuts incorrectes", Toast.LENGTH_SHORT).show();
                return;
            }

            ArrayList<Integer> dies = new ArrayList<>();
            if (dl.isChecked()) dies.add(Calendar.MONDAY);
            if (dt.isChecked()) dies.add(Calendar.TUESDAY);
            if (dc.isChecked()) dies.add(Calendar.WEDNESDAY);
            if (dj.isChecked()) dies.add(Calendar.THURSDAY);
            if (dv.isChecked()) dies.add(Calendar.FRIDAY);
            if (ds.isChecked()) dies.add(Calendar.SATURDAY);
            if (dg.isChecked()) dies.add(Calendar.SUNDAY);

            Intent intent = new Intent(AlarmClock.ACTION_SET_ALARM)
                    .putExtra(AlarmClock.EXTRA_HOUR, hora)
                    .putExtra(AlarmClock.EXTRA_MINUTES, minuts)
                    .putExtra(AlarmClock.EXTRA_MESSAGE, missatge)
                    .putExtra(AlarmClock.EXTRA_DAYS, dies);

            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
            } else {
                Toast.makeText(this, "No hi ha cap aplicació de rellotge disponible", Toast.LENGTH_LONG).show();
            }
        });
    }
}
