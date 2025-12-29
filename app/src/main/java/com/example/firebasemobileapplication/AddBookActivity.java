package com.example.firebasemobileapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

public class AddBookActivity extends AppCompatActivity {

    EditText titleEt, authorEt, isbnEt, yearEt;
    Button saveBookBtn;
    FirebaseFirestore db;
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_book);

        titleEt = findViewById(R.id.titleEt);
        authorEt = findViewById(R.id.authorEt);
        isbnEt = findViewById(R.id.isbnEt);
        yearEt = findViewById(R.id.yearEt);
        saveBookBtn = findViewById(R.id.saveBookBtn);

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        saveBookBtn.setOnClickListener(v -> saveBook());
    }

    private void saveBook() {
        String t = titleEt.getText().toString().trim();
        String a = authorEt.getText().toString().trim();
        String i = isbnEt.getText().toString().trim();
        String y = yearEt.getText().toString().trim();

        if (t.isEmpty() || a.isEmpty() || i.isEmpty() || y.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        String uid = auth.getCurrentUser().getUid();
        String id = db.collection("books").document(uid)
                .collection("userBooks").document().getId();

        Map<String, Object> book = new HashMap<>();
        book.put("id", id);
        book.put("title", t);
        book.put("author", a);
        book.put("isbn", i);
        book.put("year", y);

        db.collection("books").document(uid)
                .collection("userBooks")
                .document(id)
                .set(book)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(this, "Book added", Toast.LENGTH_SHORT).show();
                    finish(); // go back to main
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}
