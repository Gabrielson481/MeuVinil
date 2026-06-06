package com.example.meu_vinil;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class Cadastro_Artista extends AppCompatActivity implements ArtistaAdapter.OnArtistaListener {

    private EditText txtCadastroArtista;
    private Button btnCadastrarArtista, btnCancelar;
    private RecyclerView rvArtistas;
    private ArtistaAdapter adapter;
    private AppDatabase db;
    private int artistaIdEditando = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cadastro_artista);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtCadastroArtista = findViewById(R.id.txtCadastroArtista);
        btnCadastrarArtista = findViewById(R.id.btnCadastrarArtista);
        btnCancelar = findViewById(R.id.btnCancelar);
        rvArtistas = findViewById(R.id.rvArtistas);
        db = AppDatabase.getInstance(this);

        rvArtistas.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ArtistaAdapter(db.artistaDao().getAllArtistas(), this);
        rvArtistas.setAdapter(adapter);

        btnCadastrarArtista.setOnClickListener(v -> {
            String nome = txtCadastroArtista.getText().toString().trim();
            if (nome.isEmpty()) return;

            if (artistaIdEditando == -1) {
                Artista novo = new Artista(nome);
                db.artistaDao().insert(novo);
            } else {
                // 1. Pegar o artista atual do banco
                Artista editando = db.artistaDao().getArtistaById(artistaIdEditando);
                String nomeAntigo = editando.nome; // Guarda o nome antigo

                // 2. Atualizar o artista
                editando.nome = nome;
                db.artistaDao().update(editando);

                // 3. Sincronizar nos vinis
                db.vinilDao().updateNomeArtistaEmVinis(nomeAntigo, nome);

                artistaIdEditando = -1;
                btnCadastrarArtista.setText("Cadastrar");
                btnCancelar.setVisibility(View.GONE);
            }
            txtCadastroArtista.setText("");
            atualizarLista();
        });

        btnCancelar.setOnClickListener(v -> {
            artistaIdEditando = -1;
            txtCadastroArtista.setText("");
            btnCadastrarArtista.setText("Cadastrar");
            btnCancelar.setVisibility(View.GONE);
        });

        findViewById(R.id.btnVoltarHome3).setOnClickListener(v -> finish());
    }

    private void atualizarLista() {
        adapter.setArtistas(db.artistaDao().getAllArtistas());
    }

    @Override
    public void onEdit(Artista artista) {
        artistaIdEditando = artista.id;
        txtCadastroArtista.setText(artista.nome);
        btnCadastrarArtista.setText("Atualizar");
        btnCancelar.setVisibility(View.VISIBLE);
    }

    @Override
    public void onDelete(Artista artista) {
        db.artistaDao().delete(artista);
        atualizarLista();
    }
}