package com.example.project1892.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.project1892.R;

public class ProfileActivity extends AppCompatActivity {

    private String userType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        userType = getIntent().getStringExtra("user_type");

        if (userType != null && userType.equals("admin")) {
            setContentView(R.layout.activity_profile_admin);
            setupAdminProfile();
        } else {
            setContentView(R.layout.activity_profile_customer);
            setupCustomerProfile();
        }
    }

    private void setupAdminProfile() {
        Button buttonAdminInfo = findViewById(R.id.buttonAdminInfo);
        Button buttonCustomerDatabase = findViewById(R.id.buttonCustomerDatabase);
        Button buttonBeachPlaceInfo = findViewById(R.id.buttonBeachPlaceInfo);
        Button buttonLogout = findViewById(R.id.buttonLogout);

        buttonAdminInfo.setOnClickListener(v -> Toast.makeText(ProfileActivity.this, "Xem thông tin admin", Toast.LENGTH_SHORT).show());
        buttonCustomerDatabase.setOnClickListener(v -> Toast.makeText(ProfileActivity.this, "Xem database khách hàng", Toast.LENGTH_SHORT).show());
        buttonBeachPlaceInfo.setOnClickListener(v -> Toast.makeText(ProfileActivity.this, "Xem thông tin Beach/Place", Toast.LENGTH_SHORT).show());
        buttonLogout.setOnClickListener(v -> {
            Toast.makeText(ProfileActivity.this, "Đăng xuất", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }

    private void setupCustomerProfile() {
        Button buttonCustomerInfo = findViewById(R.id.buttonCustomerInfo);
        Button buttonChangePassword = findViewById(R.id.buttonChangePassword);
        Button buttonViewBookedRooms = findViewById(R.id.buttonViewBookedRooms);
        Button buttonDeleteAccount = findViewById(R.id.buttonDeleteAccount);
        Button buttonLogout = findViewById(R.id.buttonLogout);

        buttonCustomerInfo.setOnClickListener(v -> Toast.makeText(ProfileActivity.this, "Xem thông tin khách hàng", Toast.LENGTH_SHORT).show());
        buttonChangePassword.setOnClickListener(v -> Toast.makeText(ProfileActivity.this, "Đổi mật khẩu", Toast.LENGTH_SHORT).show());
        buttonViewBookedRooms.setOnClickListener(v -> Toast.makeText(ProfileActivity.this, "Xem phòng đã đặt", Toast.LENGTH_SHORT).show());
        buttonDeleteAccount.setOnClickListener(v -> {
            // Show confirmation dialog
            Toast.makeText(ProfileActivity.this, "Xóa tài khoản", Toast.LENGTH_SHORT).show();
        });
        buttonLogout.setOnClickListener(v -> {
            Toast.makeText(ProfileActivity.this, "Đăng xuất", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}
