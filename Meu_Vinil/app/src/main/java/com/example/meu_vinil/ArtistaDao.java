package com.example.meu_vinil;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface ArtistaDao {

    @Insert
    void insert(Artista artista);

    @Update
    void update(Artista artista);

    @Delete
    void delete(Artista artista);

    @Query("SELECT * FROM artista_table WHERE id = :id")
    Artista getArtistaById(int id);

    @Query("SELECT * FROM artista_table ORDER BY nome ASC")
    List<Artista> getAllArtistas();

    @Query("SELECT nome FROM artista_table ORDER BY nome ASC")
    List<String> getAllNomesArtistas();
}
