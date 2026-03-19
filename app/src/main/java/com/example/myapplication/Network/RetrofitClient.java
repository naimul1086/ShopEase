package com.example.myapplication.Network;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {
    Retrofit retrofit;
    public Retrofit getClient(){
       if(retrofit==null){
           retrofit = new Retrofit.Builder()
                   .baseUrl("https://dummyjson.com/")
                   .addConverterFactory(GsonConverterFactory.create())
                   .build();
       }
        return retrofit;
    }
    public ProductApi getApi(){
        return getClient().create(ProductApi.class);
    }

}
