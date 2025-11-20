package com.example.ep_empresassucursal_20_11.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.ep_empresassucursal_20_11.database.dao.EmpresaDao;
import com.example.ep_empresassucursal_20_11.database.entity.Empresa;

@Database(entities = {Empresa.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    public abstract EmpresaDao empresaDao();

    private static AppDatabase INSTANCE;

    public static synchronized AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "app_database"
                    )
                    .allowMainThreadQueries() // Permitir consultas en el hilo principal (solo para desarrollo)
                    .build();
        }
        return INSTANCE;
    }
}
