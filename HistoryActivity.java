
package com.example.campusemergencyalert;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class HistoryActivity extends AppCompatActivity {

    RecyclerView recyclerHistory;
    TextView tvEmpty;
    DatabaseHelper databaseHelper;
    AlertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        recyclerHistory = findViewById(R.id.recyclerHistory);
        tvEmpty = findViewById(R.id.tvEmpty);

        databaseHelper = new DatabaseHelper(this);

        recyclerHistory.setLayoutManager(
                new LinearLayoutManager(this)
        );

        loadAlerts();
    }

    private void loadAlerts() {
        Cursor cursor = databaseHelper.getAllAlerts();

        if (cursor.getCount() == 0) {
            tvEmpty.setVisibility(View.VISIBLE);
            recyclerHistory.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            recyclerHistory.setVisibility(View.VISIBLE);
        }

        if (adapter != null) {
            adapter.closeCursor();
        }

        adapter = new AlertAdapter(cursor);
        recyclerHistory.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (databaseHelper != null && recyclerHistory != null) {
            loadAlerts();
        }
    }

    @Override
    protected void onDestroy() {
        if (adapter != null) {
            adapter.closeCursor();
        }
        super.onDestroy();
    }
}
