package com.example.trabajopractico4.ui.mostrar;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.trabajopractico4.modelo.Producto;

import java.util.Comparator;
import java.util.List;

public class MostrarViewModel extends ViewModel {
    private MutableLiveData<List<Producto>> lista;
    public LiveData<List<Producto>> getLista(){
        if (lista==null){
            lista = new MutableLiveData<>();
        }
        return lista;
    }
    public void actualizar(){
        Producto.getLista().sort(Comparator.comparing(Producto::getDescripcion,String.CASE_INSENSITIVE_ORDER));
        lista.setValue(Producto.getLista());
    }
}