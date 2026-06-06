package com.example.meu_vinil;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

// Atualizado para a versão 4 para refletir a mudança na entidade Vinil
@Database(entities = {Vinil.class, Artista.class, Usuario.class}, version = 4)
public abstract class AppDatabase extends RoomDatabase {

    public abstract VinilDao vinilDao();
    public abstract ArtistaDao artistaDao();
    public abstract UsuarioDao usuarioDao();

    private static volatile AppDatabase INSTANCE;

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "meu_vinil_database")
                            .allowMainThreadQueries()
                            // fallbackToDestructiveMigration deleta o banco antigo e cria um novo
                            // se a estrutura das tabelas mudar, evitando erros de migração.
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}