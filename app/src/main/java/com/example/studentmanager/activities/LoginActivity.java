package com.example.studentmanager.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.sqlite.R;
import com.example.studentmanager.dal.DBHelper;

public class LoginActivity extends AppCompatActivity {
    EditText edtUser, edtPass;
    Button btnLogin;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edtUser = findViewById(R.id.edtUser);
        edtPass = findViewById(R.id.edtPass);
        btnLogin = findViewById(R.id.btnLogin);

        dbHelper = new DBHelper(this);

        btnLogin.setOnClickListener(v -> login());
    }

    private void login() {
        String user = edtUser.getText().toString();
        String pass = edtPass.getText().toString();
        
        if (dbHelper.checkLogin(user, pass)) {
            SharedPreferences sp = getSharedPreferences("LOGIN", MODE_PRIVATE);
            SharedPreferences.Editor editor = sp.edit();

            editor.putString("username", user);
            editor.putBoolean("isLogin", true);
            editor.apply();

            startActivity(new Intent(this, ScoreActivity.class));
            finish();
        } else {
            Toast.makeText(this, "Login failed", Toast.LENGTH_SHORT).show();
        }
    }
}
