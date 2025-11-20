package com.example.ep_empresassucursal_20_11.database.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;
import androidx.room.Index;

@Entity(
        tableName = "empresa"
)
public class Empresa {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String nombre;
    public String telefono;
    public String domicilio;
    public String observaciones;
    public String contacto;
    public String abreviatura;

    public boolean esPendienteSincronizar;

    public Empresa() {}

    public Empresa(int id, String nombre, String telefono, String domicilio, String observaciones, String contacto, String abreviatura, boolean esPendienteSincronizar) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.domicilio = domicilio;
        this.observaciones = observaciones;
        this.contacto = contacto;
        this.abreviatura = abreviatura;
        this.esPendienteSincronizar = esPendienteSincronizar;
    }
}
