package com.example.egzamin1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText editEmail, editPassword, editPasswordRepeat;
    Button btnSubmit;
    TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Toast.makeText(this, "Autor Natalia Mamet | Pesel:12345", Toast.LENGTH_LONG).show();

        editEmail = findViewById(R.id.editEmail);
        editPassword = findViewById(R.id.editPassword);
        editPasswordRepeat = findViewById(R.id.editPasswordRepeat);
        btnSubmit = findViewById(R.id.btnSubmit);
        textResult = findViewById(R.id.textResult);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = editEmail.getText().toString().trim();
                String password = editPassword.getText().toString();
                String passwordRepeat = editPasswordRepeat.getText().toString();

                if (!email.contains("@")) {
                    textResult.setText("Nieprawidłowy adres e-mail");
                } else if (!password.equals(passwordRepeat)) {
                    textResult.setText("Hasła się różnią");
                } else {
                    textResult.setText("Witaj " + email);
                }
            }
        });
    }
}