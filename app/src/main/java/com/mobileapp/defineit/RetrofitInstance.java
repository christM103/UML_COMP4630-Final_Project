package com.mobileapp.defineit;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitInstance {
    private static Retrofit retrofit;

    private static final String BASE_URL = "https://api.dictionaryapi.dev/api/v2/entries/en";

    public RetrofitInstance() {}

    public static Retrofit getRetrofitInstSance() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }

    //public static DictionaryApiService getDictionaryApiService() {
        //return getRetrofitInstance().create(DictionaryApiService.class);
   //}


}
