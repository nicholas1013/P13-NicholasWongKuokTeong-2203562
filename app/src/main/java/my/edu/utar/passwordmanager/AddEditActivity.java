package my.edu.utar.passwordmanager;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddEditActivity extends AppCompatActivity {

    EditText site, username, password, extraPin, securityQuestion, securityAnswer;
    Button saveBtn;
    AppDatabase db;
    int passwordId = -1;  // Default: new password

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit);

        // Initialize views
        site = findViewById(R.id.site);
        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        saveBtn = findViewById(R.id.saveBtn);
        extraPin = findViewById(R.id.extraPin);
        securityQuestion = findViewById(R.id.securityQuestion);
        securityAnswer = findViewById(R.id.securityAnswer);


        // Get database instance
        db = AppDatabase.getInstance(this);

        // Check if this is an edit (id passed from MainActivity)
        if(getIntent() != null && getIntent().hasExtra("id")) {
            passwordId = getIntent().getIntExtra("id", -1);
            site.setText(getIntent().getStringExtra("site"));
            username.setText(getIntent().getStringExtra("username"));
            password.setText(getIntent().getStringExtra("password"));
            extraPin.setText(getIntent().getStringExtra("extraPin"));
            securityQuestion.setText(getIntent().getStringExtra("securityQuestion"));
            securityAnswer.setText(getIntent().getStringExtra("securityAnswer"));

        }

        // Save button click
        saveBtn.setOnClickListener(v -> {
            String s = site.getText().toString().trim();
            String u = username.getText().toString().trim();
            String p = password.getText().toString().trim();
            String ep = extraPin.getText().toString().trim();
            String sq = securityQuestion.getText().toString().trim();
            String sa = securityAnswer.getText().toString().trim();

            if(s.isEmpty() || u.isEmpty() || p.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if(passwordId == -1) {
                // Insert new password
                db.passwordDao().insert(new Password(s, u, p, ep, sq, sa));
                Toast.makeText(this, "Password Added", Toast.LENGTH_SHORT).show();
            } else {
                // Update existing password
                db.passwordDao().update(new Password(passwordId, s, u, p, ep, sq, sa));
                Toast.makeText(this, "Password Updated", Toast.LENGTH_SHORT).show();
            }

            // Return to MainActivity
            finish();
        });
    }
}


