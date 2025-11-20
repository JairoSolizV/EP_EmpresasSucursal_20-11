package com.example.ep_empresassucursal_20_11.database.dao;

import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.example.ep_empresassucursal_20_11.database.entity.Empresa;

import java.util.List;

public interface EmpresaDao {

    @Query("SELECT * FROM empresa")
    List<Empresa> obtenerTodos();

    @Query("SELECT * FROM empresa WHERE id = :id")
    Empresa obtenerPorId(int id);

    @Query("SELECT * FROM empresa WHERE esPendienteSincronizar = 1")
    List<Empresa> obtenerPendientesSincronizar();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertar(Empresa empresa);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertarTodos(List<Empresa> empresa);

    @Update
    void actualizar(Empresa empresa);

    @Query("DELETE FROM empresa")
    void eliminarTodos();

}
