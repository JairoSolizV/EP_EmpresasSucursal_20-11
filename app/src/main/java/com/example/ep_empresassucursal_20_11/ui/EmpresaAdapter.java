package com.example.ep_empresassucursal_20_11.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ep_empresassucursal_20_11.R;
import com.example.ep_empresassucursal_20_11.database.AppDatabase;
import com.example.ep_empresassucursal_20_11.database.entity.Empresa;

import java.util.List;

public class EmpresaAdapter extends RecyclerView.Adapter<EmpresaAdapter.EmpresaViewHolder> {
    private List<Empresa> empresas;
    private AppDatabase database;

    public EmpresaAdapter(List<Empresa> empresas, AppDatabase database) {
        this.empresas = empresas;
        this.database = database;
    }

    @NonNull
    @Override
    public EmpresaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_empresas, parent, false);
        return new EmpresaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EmpresaViewHolder holder, int position) {
        Empresa empresa = empresas.get(position);
        holder.bind(empresa);
    }

    @Override
    public int getItemCount() {
        return empresas != null ? empresas.size() : 0;
    }

    public void updateEmpresas(List<Empresa> nuevasEmpresa) {
        this.empresas = nuevasEmpresa;
        notifyDataSetChanged();
    }

    class EmpresaViewHolder extends RecyclerView.ViewHolder {
        private TextView textNombre;
        private TextView textTelefonos;
        private TextView textDomicilio;
        private TextView textObservaciones;
        private TextView textContacto;
        private TextView textAbreviatura;
        private TextView textEstado;


        EmpresaViewHolder(@NonNull View itemView) {
            super(itemView);
            textNombre = itemView.findViewById(R.id.textNombre);
            textTelefonos = itemView.findViewById(R.id.textTelefonos);
            textDomicilio = itemView.findViewById(R.id.textDomicilio);
            textObservaciones = itemView.findViewById(R.id.textObservaciones);
            textContacto = itemView.findViewById(R.id.textContacto);
            textAbreviatura = itemView.findViewById(R.id.textAbreviatura);
        }

        void bind(Empresa empresa) {
            textNombre.setText(empresa.nombre != null ? empresa.nombre : "");
            textTelefonos.setText(empresa.telefono != null ? empresa.telefono : "");
            textDomicilio.setText(empresa.domicilio != null ? empresa.domicilio : "");
            textObservaciones.setText(empresa.observaciones != null ? empresa.observaciones : "");
            textContacto.setText(empresa.contacto != null ? empresa.contacto : "");
            textAbreviatura.setText(empresa.abreviatura != null ? empresa.abreviatura : "");



            // Mostrar estado de sincronización
            if (empresa.esPendienteSincronizar) {
                textEstado.setText("⏳ Pendiente de sincronizar");
                textEstado.setVisibility(View.VISIBLE);
            } else {
                textEstado.setVisibility(View.GONE);
            }
        }
    }
}

