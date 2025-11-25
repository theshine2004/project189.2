package com.example.project1892.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.project1892.R;

public class AdminLoginActivity extends AppCompatActivity {

    private EditText editTextUsername, editTextPassword;
    private Button buttonLoginAdmin, buttonRegisterAdmin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_login);

        editTextUsername = findViewById(R.id.editTextUsername);
        editTextPassword = findViewById(R.id.editTextPassword);
        buttonLoginAdmin = findViewById(R.id.buttonLoginAdmin);
        buttonRegisterAdmin = findViewById(R.id.buttonRegisterAdmin);

        buttonLoginAdmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle admin login
                Toast.makeText(AdminLoginActivity.this, "Đăng nhập admin thành công!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(AdminLoginActivity.this, MainActivity.class);
                intent.putExtra("user_type", "admin");
                startActivity(intent);
                finish();
            }
        });

        buttonRegisterAdmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(AdminLoginActivity.this, RegisterAdminActivity.class));
            }
        });
    }
}
