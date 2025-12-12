package com.mobileapp.defineit;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

// Retrofit instance for the API
public class RetrofitInstance {
    private static Retrofit retrofit;

    // Base URL for the API
    private static final String BASE_URL = "https://api.dictionaryapi.dev/api/v2/entries/";

    public RetrofitInstance() {}

    // Gets the Retrofit instance for the API
    public static Retrofit getRetrofitInstance() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }

    // Gets the API service for the API (DictionaryApiService)
    public static DictionaryApiService getDictionaryApiService() {
        return getRetrofitInstance().create(DictionaryApiService.class);
   }


}
