package com.example.firebasemobileapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.*;
import com.google.firebase.auth.FirebaseAuth;

public class ForgotPasswordActivity extends AppCompatActivity {

    EditText email;
    Button resetBtn;
    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        email = findViewById(R.id.email);
        resetBtn = findViewById(R.id.resetBtn);
        mAuth = FirebaseAuth.getInstance();

        resetBtn.setOnClickListener(v -> {
            String e = email.getText().toString().trim();
            if (!Patterns.EMAIL_ADDRESS.matcher(e).matches()) {
                email.setError("Invalid Email");
                return;
            }

            mAuth.sendPasswordResetEmail(e)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            Toast.makeText(ForgotPasswordActivity.this, "Reset email sent!", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(ForgotPasswordActivity.this, "Error: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
        });
    }
}
