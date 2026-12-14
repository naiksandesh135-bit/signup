package com.example.signup;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Signin extends AppCompatActivity {

    EditText eusername, epwd;
    Button login;
    int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signin);

        eusername = findViewById(R.id.username);
        epwd = findViewById(R.id.password);
        login = findViewById(R.id.login);

        String regemail = getIntent().getStringExtra("email");
        String regpwd = getIntent().getStringExtra("userpwd");

        login.setOnClickListener(view -> {
            String newemail = eusername.getText().toString();
            String newpwd = epwd.getText().toString();

            if (newemail.equals(regemail) && newpwd.equals(regpwd)) {
                Toast.makeText(this, "Login Successful", Toast.LENGTH_LONG).show();
                startActivity(new Intent(this, Welcome.class));
                eusername.setText("");
                epwd.setText("");
            } else {
                count++;
                Toast.makeText(this, "Login Failed " + count, Toast.LENGTH_LONG).show();
                if (count == 3) {
                    login.setEnabled(false);
                }
            }
        });
    }
}