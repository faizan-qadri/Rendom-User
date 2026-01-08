package com.android.randomuser.api;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {

    @GET("api/?results=20")
    Call<ApiResponse> getUSers();
}
