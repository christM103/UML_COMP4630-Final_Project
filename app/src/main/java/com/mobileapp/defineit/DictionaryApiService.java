package com.mobileapp.defineit;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface DictionaryApiService {
    // Gets a word from the API
    @GET("en/{word}")
    // Returns a List of WordResult objects
    Call<List<WordResult>> getWord(@Path("word") String word);

}
