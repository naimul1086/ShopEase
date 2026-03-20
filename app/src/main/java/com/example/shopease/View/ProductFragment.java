package com.example.shopease.View;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shopease.Adapter.ProductAdapter;
import com.example.shopease.R;
import com.example.shopease.ViewModel.ProductViewModel;

public class ProductFragment extends Fragment {

    RecyclerView recyclerView;
    ProductViewModel productViewModel;
    ProductAdapter productAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_product, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.productView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        productViewModel = new ViewModelProvider(this).get(ProductViewModel.class);
        productViewModel.getProducts().observe(getViewLifecycleOwner(),productsItems -> {
            if(productsItems!=null){
                productAdapter=new ProductAdapter(getContext(),productsItems);
                recyclerView.setAdapter(productAdapter);
                Log.d("ProductFragment", "Products loaded: " + productsItems.size());
            }
            else Log.e("ProductFragment", "Products list is null");
        });



    }
}