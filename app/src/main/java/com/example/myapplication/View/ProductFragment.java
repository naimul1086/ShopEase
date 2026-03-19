package com.example.myapplication.View;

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

import com.example.myapplication.Adapter.ProductAdapter;
import com.example.myapplication.Model.ProductsItem;
import com.example.myapplication.Model.ResponseData;
import com.example.myapplication.Network.ProductApi;
import com.example.myapplication.Network.RetrofitClient;
import com.example.myapplication.R;
import com.example.myapplication.ViewModel.ProductViewModel;

import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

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