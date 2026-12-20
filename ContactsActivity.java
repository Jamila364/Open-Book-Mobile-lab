
package com.example.campusemergencyalert;

import android.os.Bundle;
import android.widget.*;
import android.database.Cursor;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ContactsActivity extends AppCompatActivity {

    EditText etName, etPhone;
    Button btnAddContact;
    ListView listContacts;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contacts);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        btnAddContact = findViewById(R.id.btnAddContact);
        listContacts = findViewById(R.id.listContacts);

        databaseHelper = new DatabaseHelper(this);

        loadContacts();

        btnAddContact.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();

            if (name.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this,
                        "Enter name and phone",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            boolean saved =
                    databaseHelper.insertContact(name, phone);

            if (saved) {
                Toast.makeText(this,
                        "Contact Saved Successfully!",
                        Toast.LENGTH_SHORT).show();

                etName.setText("");
                etPhone.setText("");

                loadContacts();
            }
        });
    }

    private void loadContacts() {

        Cursor cursor = databaseHelper.getAllContacts();

        ArrayList<String> contacts = new ArrayList<>();

        while (cursor.moveToNext()) {
            String name = cursor.getString(1);
            String phone = cursor.getString(2);

            contacts.add(name + " - " + phone);
        }

        cursor.close();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                contacts
        );

        listContacts.setAdapter(adapter);
    }
}
