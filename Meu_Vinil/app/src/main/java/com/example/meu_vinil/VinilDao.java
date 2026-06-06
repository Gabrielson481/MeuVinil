package com.example.meu_vinil;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface VinilDao {
    @Insert
    void insert(Vinil vinil);

    @Update
    void update(Vinil vinil);

    @Delete
    void delete(Vinil vinil);

    @Query("UPDATE vinil_table SET artista = :novoNome WHERE artista = :antigoNome")
    void updateNomeArtistaEmVinis(String antigoNome, String novoNome);

    // BUSCA APENAS VINIS DE UM USUÁRIO ESPECÍFICO
    @Query("SELECT * FROM vinil_table WHERE usuarioId = :usuarioId ORDER BY titulo ASC")
    List<Vinil> getAllVinisByUser(int usuarioId);

    // BUSCA POR TITULO/ARTISTA APENAS PARA O USUÁRIO LOGADO
    @Query("SELECT * FROM vinil_table WHERE usuarioId = :usuarioId AND (titulo LIKE '%' || :busca || '%' OR artista LIKE '%' || :busca || '%') ORDER BY titulo ASC")
    List<Vinil> buscarPorTituloOuArtista(String busca, int usuarioId);

    @Query("SELECT * FROM vinil_table WHERE id = :id")
    Vinil getVinilById(int id);
}