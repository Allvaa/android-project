package com.example.slanglib.api;

import com.example.slanglib.model.DefineResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface DefineApiService {
    @GET("define")
    Call<DefineResponse> getDefinition(@Query("term") String term);
}