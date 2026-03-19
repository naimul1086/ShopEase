package com.example.myapplication.Network;

import com.example.myapplication.Model.ResponseData;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ProductApi {
    @GET("products")
    Call<ResponseData> getProducts();
}
