package com.example.slanglib.api;

import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {
    private static Retrofit retrofit;
    private static String currentBaseUrl;

    private ApiClient() {}

    public static DefineApiService getService(String baseUrl) {
        String normalizedUrl = baseUrl.endsWith("/") ? baseUrl : baseUrl + "/";

        if (retrofit == null || !normalizedUrl.equals(currentBaseUrl)) {
            OkHttpClient okHttpClient = new OkHttpClient.Builder()
                    .connectTimeout(10, TimeUnit.SECONDS)
                    .readTimeout(15, TimeUnit.SECONDS)
                    .writeTimeout(10, TimeUnit.SECONDS)
                    .build();

            retrofit = new Retrofit.Builder()
                    .baseUrl(normalizedUrl)
                    .client(okHttpClient)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();

            currentBaseUrl = normalizedUrl;
        }

        return retrofit.create(DefineApiService.class);
    }
}