package com.example.firebasemobileapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import com.google.firebase.auth.FirebaseAuth;

public class MainActivity2 extends AppCompatActivity {

    Button addBookBtn, viewBooksBtn, logoutBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        addBookBtn = findViewById(R.id.addBookBtn);
        viewBooksBtn = findViewById(R.id.viewBooksBtn);
        logoutBtn = findViewById(R.id.logoutBtn);

        addBookBtn.setOnClickListener(v ->
                startActivity(new Intent(this, AddBookActivity.class)));

        viewBooksBtn.setOnClickListener(v ->
                startActivity(new Intent(this, ViewBooksActivity.class)));

        logoutBtn.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
}
