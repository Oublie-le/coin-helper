package com.example.coinhelper.Activity;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.example.coinhelper.Bean.User;
import com.example.coinhelper.Manage.UserManager;
import com.example.coinhelper.R;
import com.google.android.material.snackbar.Snackbar;

public class RegisterActivity extends AppCompatActivity {

    private Button ButtonRegister;
    private TextView textUsername;
    private TextView textPassword;
    private TextView textPassword2;
    @SuppressLint({"WrongViewCast", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        textPassword = findViewById(R.id.editTextPassword);
        textPassword2= findViewById(R.id.editTextPassword2);
        textUsername = findViewById(R.id.editTextUsername);
        ButtonRegister = findViewById(R.id.buttonRegister);
        ButtonRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String password1 = textPassword.getText().toString();
                String password2 = textPassword2.getText().toString();
                if(password1.equals(password2)){
                    User user = new User (textUsername.getText().toString(),password2);
                    UserManager userManager = new UserManager(RegisterActivity.this);
                    long status = userManager.addUser(user);
                    if(status<0){
                        /**
                         *
                         *可能账号密码为空
                         * */
                        Snackbar.make(findViewById(android.R.id.content), "该用户已存在", Snackbar.LENGTH_LONG).show();
                    }else{
                        Snackbar.make(findViewById(android.R.id.content), "注册成功", Snackbar.LENGTH_LONG).show();
                        startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
                        finish();
                    }
                }else{
                    Snackbar.make(findViewById(android.R.id.content), "两次密码不一致", Snackbar.LENGTH_LONG).show();
                }
            }
        });

    }
}