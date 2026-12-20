
package com.example.campusemergencyalert;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class SendAlertActivity extends AppCompatActivity {

    Spinner spEmergency;
    EditText etDescription;
    Button btnSend;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_send_alert);

        spEmergency = findViewById(R.id.spEmergency);
        etDescription = findViewById(R.id.etDescription);
        btnSend = findViewById(R.id.btnSend);

        databaseHelper = new DatabaseHelper(this);

        String[] types = {
                "Medical Emergency",
                "Accident",
                "Security Issue",
                "Other"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                types
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spEmergency.setAdapter(adapter);

        btnSend.setOnClickListener(v -> {

            String type = spEmergency.getSelectedItem().toString();
            String description =
                    etDescription.getText().toString().trim();

            if (description.isEmpty()) {
                etDescription.setError("Enter description");
                return;
            }

            String date = new SimpleDateFormat(
                    "dd-MM-yyyy HH:mm",
                    Locale.getDefault()
            ).format(new Date());

            boolean saved = databaseHelper.insertAlert(
                    type, description, date
            );

            if (saved) {
                Toast.makeText(this,
                        "Emergency Alert Saved Successfully!",
                        Toast.LENGTH_LONG).show();

                finish();
            } else {
                Toast.makeText(this,
                        "Error saving alert",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
