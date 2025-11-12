package com.example.pt4_roger_ferr;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Intent2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity2_main);

        EditText editUrl = findViewById(R.id.editUrl);
        Button btnOpen = findViewById(R.id.btnOpenWeb);

        btnOpen.setOnClickListener(v -> {
            String url = editUrl.getText().toString().trim();
            if (!url.isEmpty()) {
                if (!url.startsWith("http://") && !url.startsWith("https://")) {
                    url = "https://" + url;
                }

                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));

                if (intent.resolveActivity(getPackageManager()) != null) {
                    startActivity(intent);
                } else {
                    Toast.makeText(this, "No hi ha cap app per obrir aquesta URL", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Introdueix una URL vàlida", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
