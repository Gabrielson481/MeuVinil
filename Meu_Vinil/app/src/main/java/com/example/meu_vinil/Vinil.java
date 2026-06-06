package com.example.meu_vinil;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "vinil_table")
public class Vinil {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public int usuarioId; // ID do dono do vinil
    public String titulo;
    public String artista;
    public String anoLancamento;

    public Vinil(String titulo, String artista, String anoLancamento, int usuarioId) {
        this.titulo = titulo;
        this.artista = artista;
        this.anoLancamento = anoLancamento;
        this.usuarioId = usuarioId;
    }
}