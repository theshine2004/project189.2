package com.example.project1892.Activity;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.project1892.R;

import java.util.Calendar;

public class RegisterAdminActivity extends AppCompatActivity {

    private EditText editTextUsername, editTextPassword, editTextFullName, editTextPhone, editTextBirthDate;
    private RadioGroup radioGroupGender;
    private Button buttonRegisterAdmin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_admin);

        editTextUsername = findViewById(R.id.editTextUsername);
        editTextPassword = findViewById(R.id.editTextPassword);
        editTextFullName = findViewById(R.id.editTextFullName);
        editTextPhone = findViewById(R.id.editTextPhone);
        editTextBirthDate = findViewById(R.id.editTextBirthDate);
        radioGroupGender = findViewById(R.id.radioGroupGender);
        buttonRegisterAdmin = findViewById(R.id.buttonRegisterAdmin);

        editTextBirthDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog();
            }
        });

        buttonRegisterAdmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle admin registration
                // After successful registration, navigate back to AdminLoginActivity
                Toast.makeText(RegisterAdminActivity.this, "Đăng ký admin thành công!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(RegisterAdminActivity.this, AdminLoginActivity.class));
                finish();
            }
        });
    }

    private void showDatePickerDialog() {
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        editTextBirthDate.setText(dayOfMonth + "/" + (monthOfYear + 1) + "/" + year);
                    }
                }, year, month, day);
        datePickerDialog.show();
    }
}
