package com.example.trabajopractico4.ui.mostrar;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.trabajopractico4.databinding.FragmentMostrarBinding;
import com.example.trabajopractico4.modelo.ProductoAdapter;

public class MostrarFragment extends Fragment {

    private MostrarViewModel vm;
    private FragmentMostrarBinding b;

    public static MostrarFragment newInstance() {
        return new MostrarFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        b = FragmentMostrarBinding.inflate(inflater,container,false);
        return b.getRoot();
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        vm = new ViewModelProvider(this).get(MostrarViewModel.class);
        ProductoAdapter pa = new ProductoAdapter();
        vm.getLista().observe(getViewLifecycleOwner(),lista->{
            pa.setLista(lista);
            RecyclerView.LayoutManager lm = new GridLayoutManager(getContext(), 1, LinearLayoutManager.VERTICAL,false);
            b.rvLista.setLayoutManager(lm);
            b.rvLista.setAdapter(pa);
        });
        vm.actualizar();
    }

}