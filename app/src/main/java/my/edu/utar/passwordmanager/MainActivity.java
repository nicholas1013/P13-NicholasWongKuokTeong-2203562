package my.edu.utar.passwordmanager;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        Button addBtn = findViewById(R.id.addBtn);
        Button logoutBtn = findViewById(R.id.logoutBtn);

        db = AppDatabase.getInstance(this);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadData();

        // Open AddEditActivity to add new password
        addBtn.setOnClickListener(v -> {
            startActivity(new Intent(this, AddEditActivity.class));
        });

        logoutBtn.setOnClickListener(v -> {
            // Go back to LoginActivity
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            // Clear the back stack so user cannot press back to return to MainActivity
            startActivity(intent);
            finish();
        });

    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData(); // refresh list after add/edit
    }

    private void loadData() {
        List<Password> list = db.passwordDao().getAll();
        recyclerView.setAdapter(new PasswordAdapter(this, list, db));
    }
}
