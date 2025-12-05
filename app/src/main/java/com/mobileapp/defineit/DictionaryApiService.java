package com.mobileapp.defineit;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

// Define the API interface with a method to fetch a word
public interface DictionaryApiService {

    @GET("en/{word}")
    Call<List<WordResult>> getWord(@Path("word") String word);

}
