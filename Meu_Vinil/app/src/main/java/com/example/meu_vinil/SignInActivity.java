package com.example.meu_vinil;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SignInActivity extends AppCompatActivity {

    private EditText txtEmail, txtPassword, txtPasswordConfirm;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sigin);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            int paddingPx = (int) (24 * getResources().getDisplayMetrics().density);
            v.setPadding(systemBars.left + paddingPx, systemBars.top + paddingPx, systemBars.right + paddingPx, systemBars.bottom + paddingPx);
            return insets;
        });

        db = AppDatabase.getInstance(this);
        txtEmail = findViewById(R.id.TxtEmail);
        txtPassword = findViewById(R.id.TxtPassword);
        txtPasswordConfirm = findViewById(R.id.TxtPasswordConfirm);
        Button btnCadastrar = findViewById(R.id.btnCadastrar);

        findViewById(R.id.btnVoltarSignin).setOnClickListener(v -> finish());

        btnCadastrar.setOnClickListener(v -> {
            String email = txtEmail.getText().toString().trim();
            String senha = txtPassword.getText().toString().trim();
            String confirma = txtPasswordConfirm.getText().toString().trim();

            if (email.isEmpty() || senha.isEmpty() || confirma.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, "Formato de e-mail inválido!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (senha.length() < 6) {
                Toast.makeText(this, "A senha deve ter pelo menos 6 caracteres!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!senha.equals(confirma)) {
                Toast.makeText(this, "As senhas não coincidem!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (db.usuarioDao().verificarEmail(email) != null) {
                Toast.makeText(this, "Este e-mail já está cadastrado!", Toast.LENGTH_SHORT).show();
            } else {
                Usuario novoUsuario = new Usuario(email, email, senha);
                db.usuarioDao().insert(novoUsuario);
                Toast.makeText(this, "Usuário cadastrado com sucesso!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}