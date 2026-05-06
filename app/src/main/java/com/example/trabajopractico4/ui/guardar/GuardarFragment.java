package com.example.trabajopractico4.ui.guardar;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.trabajopractico4.databinding.FragmentGuardarBinding;

public class GuardarFragment extends Fragment {

    private GuardarViewModel vm;
    private FragmentGuardarBinding b;

    public static GuardarFragment newInstance() {
        return new GuardarFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        b = FragmentGuardarBinding.inflate(inflater,container,false);

        return b.getRoot();
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        vm = new ViewModelProvider(this).get(GuardarViewModel.class);
        b.btGuardar.setOnClickListener(view->{
            vm.guardar(
                b.etCodigo.getText().toString(),
                b.etNombre.getText().toString(),
                b.etDescripcion.getText().toString(),
                b.etPrecio.getText().toString()
            );
        });
        vm.getToastOK().observe(getViewLifecycleOwner(),mensaje->{
            String s = mensaje.getMensaje();
            if (s!=null){
                Toast.makeText(getContext(), s, Toast.LENGTH_LONG).show();
                b.etCodigo.setText("");
                b.etNombre.setText("");
                b.etDescripcion.setText("");
                b.etPrecio.setText("");
            }
        });
        vm.getToastError().observe(getViewLifecycleOwner(),mensaje -> {
            String s = mensaje.getMensaje();
            if(s!=null){
                Toast.makeText(getContext(), s, Toast.LENGTH_LONG).show();
            }
        });
    }



}