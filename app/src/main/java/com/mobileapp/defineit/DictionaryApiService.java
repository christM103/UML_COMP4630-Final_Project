package com.mobileapp.defineit;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;


public interface DictionaryApiService {

    @GET("{word}")
    Call<List<Word>> getWord(@Path("word") String word);

}
