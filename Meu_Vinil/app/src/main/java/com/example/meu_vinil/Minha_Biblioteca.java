package com.example.meu_vinil;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class Minha_Biblioteca extends AppCompatActivity implements VinilAdapter.OnVinilListener {

    private EditText txtPesquisarVinil;
    private Button btnProcurar, btnVoltarHome4;
    private RecyclerView rvBiblioteca;
    private VinilAdapter adapter;
    private AppDatabase db;
    private int usuarioId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_minha_biblioteca);

        usuarioId = getSharedPreferences("UserPrefs", MODE_PRIVATE).getInt("usuarioId", -1);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtPesquisarVinil = findViewById(R.id.txtPesquisarVinil);
        btnProcurar = findViewById(R.id.btnProcurar);
        rvBiblioteca = findViewById(R.id.rvBiblioteca);
        btnVoltarHome4 = findViewById(R.id.btnVoltarHome4);
        db = AppDatabase.getInstance(this);

        rvBiblioteca.setLayoutManager(new LinearLayoutManager(this));
        adapter = new VinilAdapter(db.vinilDao().getAllVinisByUser(usuarioId), this);
        rvBiblioteca.setAdapter(adapter);

        btnProcurar.setOnClickListener(v -> {
            String busca = txtPesquisarVinil.getText().toString();
            if (busca.trim().isEmpty()) {
                adapter.setVinis(db.vinilDao().getAllVinisByUser(usuarioId));
            } else {
                adapter.setVinis(db.vinilDao().buscarPorTituloOuArtista(busca, usuarioId));
            }
        });

        btnVoltarHome4.setOnClickListener(v -> finish());
    }

    @Override
    public void onEdit(Vinil vinil) {
        Intent intent = new Intent(this, Adicionar_Vinil.class);
        intent.putExtra("VINIL_ID", vinil.id);
        startActivity(intent);
    }

    @Override
    public void onDelete(Vinil vinil) {
        new Thread(() -> {
            db.vinilDao().delete(vinil);
            runOnUiThread(() -> adapter.setVinis(db.vinilDao().getAllVinisByUser(usuarioId)));
        }).start();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Atualiza a lista ao voltar para esta tela (caso tenha editado algo)
        adapter.setVinis(db.vinilDao().getAllVinisByUser(usuarioId));
    }
}