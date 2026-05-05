package com.meupet.data.network;

import com.meupet.data.model.Animal;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import java.util.List;

public interface ApiService {
    @GET("api/animais")
    Call<List<Animal>> getAllUsers();

    @POST("api/animais")
    Call<Animal> createUser(@Body Animal animal);
}