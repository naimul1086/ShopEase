package com.example.myapplication.Repository;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.myapplication.Model.ProductsItem;
import com.example.myapplication.Model.ResponseData;
import com.example.myapplication.Network.ProductApi;
import com.example.myapplication.Network.RetrofitClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductRepo {
    ProductApi productApi;
    public LiveData<List<ProductsItem>>getProduct(){
        MutableLiveData<List<ProductsItem>>product=new MutableLiveData<>();
        productApi = new RetrofitClient().getApi();
        productApi.getProducts().enqueue(new Callback<ResponseData>() {
            @Override
            public void onResponse(Call<ResponseData> call, Response<ResponseData> response) {
                if(response.isSuccessful()&&response.body()!=null){
                    product.setValue(response.body().getProducts());
                }else product.setValue(null);

            }

            @Override
            public void onFailure(Call<ResponseData> call, Throwable t) {
                Log.e("From Retrofit : ",t.getMessage());
                product.setValue(null);

            }
        });
        return product;
    }
}
