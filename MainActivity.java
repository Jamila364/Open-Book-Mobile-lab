
package com.example.campusemergencyalert;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnSOS, btnHistory, btnContacts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnSOS = findViewById(R.id.btnSOS);
        btnHistory = findViewById(R.id.btnHistory);
        btnContacts = findViewById(R.id.btnContacts);

        btnSOS.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    SendAlertActivity.class);
            startActivity(intent);
        });

        btnHistory.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    HistoryActivity.class);
            startActivity(intent);
        });

        btnContacts.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    ContactsActivity.class);
            startActivity(intent);
        });
    }
}
