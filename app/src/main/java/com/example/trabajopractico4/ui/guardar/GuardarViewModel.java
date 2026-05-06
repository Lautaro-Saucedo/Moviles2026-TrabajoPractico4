package com.example.trabajopractico4.ui.guardar;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.trabajopractico4.modelo.Producto;

import java.util.Comparator;
import java.util.HashSet;

public class GuardarViewModel extends ViewModel {
    private MutableLiveData<Mensaje> toastOK;
    private MutableLiveData<Mensaje> toastError;
    public void guardar(String codigo,String nombre, String descripcion, String precio){
        if(!codigo.equals("") && !nombre.equals("") && !descripcion.equals("") && !precio.equals("")){
            int iCodigo = Integer.parseInt(codigo);
            double dPrecio = Double.parseDouble(precio);
            Producto p = new Producto(iCodigo, nombre, descripcion, dPrecio);
            if(!Producto.getLista().contains(p)){
                Producto.getLista().add(p);
                toastOK.setValue(new Mensaje("Producto Guardado"));
            } else {
                toastError.setValue(new Mensaje("El codigo ya esta en uso"));
            }
        } else {
            toastError.setValue(new Mensaje("Los campos no pueden estar vacios"));
        }
    }
    public LiveData<Mensaje> getToastOK() {
        if(toastOK == null){
            toastOK = new MutableLiveData<>();
        }
        return toastOK;
    }
    public LiveData<Mensaje> getToastError() {
        if(toastError == null){
            toastError = new MutableLiveData<>();
        }
        return toastError;
    }

    public class Mensaje{
        private String mensaje;
        private boolean handled = false;

        public Mensaje(String mensaje){
            this.mensaje=mensaje;
        }
        public String getMensaje(){
            if(handled){
                return null;
            }
            handled=true;
            return mensaje;
        }
    }
}