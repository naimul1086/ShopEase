package com.example.shopease.ViewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.example.shopease.Model.ProductsItem;
import com.example.shopease.Repository.ProductRepo;

import java.util.List;

public class ProductViewModel extends ViewModel {

    private final ProductRepo productRepo;
    private final LiveData<List<ProductsItem>> productsLiveData;

    public ProductViewModel() {
        productRepo = new ProductRepo();
        productsLiveData = productRepo.getProduct();
    }

    public LiveData<List<ProductsItem>> getProducts() {
        return productsLiveData;
    }
}
