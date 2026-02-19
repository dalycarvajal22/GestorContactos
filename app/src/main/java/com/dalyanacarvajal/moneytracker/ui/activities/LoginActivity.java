package com.dalyanacarvajal.moneytracker.ui.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.dalyanacarvajal.moneytracker.MainActivity;
import com.dalyanacarvajal.moneytracker.R;
import com.dalyanacarvajal.moneytracker.ui.viewmodels.UserViewModel;

public class LoginActivity extends AppCompatActivity {

    private EditText editUsername, editPassword;
    private Button btnLogin, btnRegister;
    private UserViewModel userViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        userViewModel = new ViewModelProvider(this).get(UserViewModel.class);

        initViews();
        setupListeners();
        createDefaultUser(); // Crear usuario por defecto (solo primera vez)
    }

    private void initViews() {
        editUsername = findViewById(R.id.edit_username);
        editPassword = findViewById(R.id.edit_password);
        btnLogin = findViewById(R.id.btn_login);
        btnRegister = findViewById(R.id.btn_register);
    }

    private void setupListeners() {
        btnLogin.setOnClickListener(v -> login());
        btnRegister.setOnClickListener(v -> register());
    }

    private void createDefaultUser() {
        SharedPreferences prefs = getSharedPreferences("app_prefs", MODE_PRIVATE);
        if (!prefs.getBoolean("first_run", false)) {
            // Crear usuario admin por defecto
            userViewModel.register("admin", "1234");
            prefs.edit().putBoolean("first_run", true).apply();
            Toast.makeText(this, "Usuario creado: admin / 1234", Toast.LENGTH_LONG).show();
        }
    }

    private void login() {
        String username = editUsername.getText().toString().trim();
        String password = editPassword.getText().toString().trim();

        if (username.isEmpty()) {
            editUsername.setError("Ingrese usuario");
            return;
        }

        if (password.isEmpty()) {
            editPassword.setError("Ingrese contraseña");
            return;
        }

        userViewModel.login(username, password, success -> {
            runOnUiThread(() -> {
                if (success) {
                    Toast.makeText(this, "¡Bienvenido " + username + "!", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(this, "Usuario o contraseña incorrectos",
                            Toast.LENGTH_SHORT).show();
                }
            });
        });
    }

    private void register() {
        String username = editUsername.getText().toString().trim();
        String password = editPassword.getText().toString().trim();

        if (username.isEmpty()) {
            editUsername.setError("Ingrese usuario");
            return;
        }

        if (password.isEmpty()) {
            editPassword.setError("Ingrese contraseña");
            return;
        }

        if (password.length() < 3) {
            editPassword.setError("Mínimo 3 caracteres");
            return;
        }

        userViewModel.register(username, password);
        Toast.makeText(this, "Usuario registrado exitosamente", Toast.LENGTH_SHORT).show();
        editUsername.setText("");
        editPassword.setText("");
    }
}