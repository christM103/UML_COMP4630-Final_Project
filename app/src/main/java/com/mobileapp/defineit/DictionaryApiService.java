package com.mobileapp.defineit;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;


public interface DictionaryApiService {

    @GET("en/{word}")
    Call<List<WordResult>> getWord(@Path("word") String word);

}
