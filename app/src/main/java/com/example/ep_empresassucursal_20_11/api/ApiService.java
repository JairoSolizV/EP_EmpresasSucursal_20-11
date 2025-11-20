package com.example.ep_empresassucursal_20_11.api;

import com.example.ep_empresassucursal_20_11.api.model.EmpresaResponse;
import com.example.ep_empresassucursal_20_11.api.model.EmpresaRequest;


import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiService {

    // GET /api/usuarios
    @GET("api/Empresas")
    Call<List<EmpresaResponse>> obtenerEmpresas();

    // POST /api/usuarios
    @POST("api/usuarios")
    Call<EmpresaResponse> crearUsuario(@Body EmpresaRequest empresa);
}
