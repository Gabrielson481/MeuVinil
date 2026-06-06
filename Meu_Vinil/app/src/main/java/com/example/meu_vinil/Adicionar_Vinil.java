package com.example.meu_vinil;

import android.os.Bundle;
import android.widget.*;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.List;

public class Adicionar_Vinil extends AppCompatActivity {

    private EditText txtTitulo, txtAno;
    private AutoCompleteTextView autoCompleteArtista;
    private Button btnAdicionar, btnVoltarHome2;
    private int vinilId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adicionar_vinil);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtTitulo = findViewById(R.id.txtTitulo);
        autoCompleteArtista = findViewById(R.id.autoCompleteArtista);
        txtAno = findViewById(R.id.txtAno);
        btnAdicionar = findViewById(R.id.btnAdicionar);
        btnVoltarHome2 = findViewById(R.id.btnVoltarHome2);

        AppDatabase db = AppDatabase.getInstance(this);

        List<String> nomesArtistas = db.artistaDao().getAllNomesArtistas();
        autoCompleteArtista.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, nomesArtistas));
        autoCompleteArtista.setThreshold(1);

        if (getIntent().hasExtra("VINIL_ID")) {
            vinilId = getIntent().getIntExtra("VINIL_ID", -1);
            Vinil v = db.vinilDao().getVinilById(vinilId);
            if (v != null) {
                txtTitulo.setText(v.titulo);
                autoCompleteArtista.setText(v.artista);
                txtAno.setText(v.anoLancamento);
                btnAdicionar.setText("Salvar Alterações");
            }
        }

        btnAdicionar.setOnClickListener(v -> {
            String titulo = txtTitulo.getText().toString().trim();
            String artistaDigitado = autoCompleteArtista.getText().toString().trim();
            String anoStr = txtAno.getText().toString().trim();

            if (!titulo.isEmpty() && !artistaDigitado.isEmpty() && !anoStr.isEmpty()) {

                // Validação do ano
                int ano = Integer.parseInt(anoStr);
                if (ano < 1900 || ano > 2050) {
                    txtAno.setError("Ano deve ser entre 1900 e 2050");
                    return;
                }

                // VALIDAÇÃO DE EXISTÊNCIA DO ARTISTA
                List<String> artistasNoBanco = db.artistaDao().getAllNomesArtistas();
                boolean artistaExiste = false;
                for (String nome : artistasNoBanco) {
                    if (nome.equalsIgnoreCase(artistaDigitado)) {
                        artistaExiste = true;
                        break;
                    }
                }

                if (!artistaExiste) {
                    autoCompleteArtista.setError("Artista não cadastrado. Cadastre-o primeiro!");
                    Toast.makeText(this, "Artista não encontrado no banco de dados.", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Se passou, prossegue com o cadastro
                int userId = getSharedPreferences("UserPrefs", MODE_PRIVATE).getInt("usuarioId", -1);

                if (vinilId == -1) {
                    Vinil novoVinil = new Vinil(titulo, artistaDigitado, anoStr, userId);
                    db.vinilDao().insert(novoVinil);
                } else {
                    Vinil vinilEditado = db.vinilDao().getVinilById(vinilId);
                    vinilEditado.titulo = titulo;
                    vinilEditado.artista = artistaDigitado;
                    vinilEditado.anoLancamento = anoStr;
                    db.vinilDao().update(vinilEditado);
                }
                Toast.makeText(this, "Vinil salvo!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
            }
        });

        btnVoltarHome2.setOnClickListener(v -> finish());
    }
}