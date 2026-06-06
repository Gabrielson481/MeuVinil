package com.example.meu_vinil;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "artista_table")
public class Artista {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String nome;

    public Artista() {
    }

    public Artista(String nome) {
        this.nome = nome;
    }
}