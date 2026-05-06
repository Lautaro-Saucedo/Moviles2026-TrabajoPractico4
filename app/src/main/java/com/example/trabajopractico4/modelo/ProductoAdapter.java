package com.example.trabajopractico4.modelo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.trabajopractico4.databinding.CardProductoBinding;

import java.util.List;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ViewHolderProducto> {
    private List<Producto> lista;

    public ProductoAdapter (){}
    public void setLista(List<Producto> lista){
        this.lista=lista;
    }

    @NonNull
    @Override
    public ViewHolderProducto onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        CardProductoBinding b = CardProductoBinding.inflate(LayoutInflater.from(parent.getContext()),parent,false);
        return new ViewHolderProducto(b.getRoot());
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderProducto holder, int position) {
        Producto p = lista.get(position);
        holder.b.etCodigo.setText(p.getCodigo()+"");
        holder.b.etNombre.setText(p.getNombre());
        holder.b.etDescripcion.setText(p.getDescripcion());
        holder.b.etPrecio.setText("$ "+p.getPrecio());
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public class ViewHolderProducto extends RecyclerView.ViewHolder {
        private CardProductoBinding b;
        public ViewHolderProducto(@NonNull View itemView) {
            super(itemView);
            b = CardProductoBinding.bind(itemView);
        }
    }
}
