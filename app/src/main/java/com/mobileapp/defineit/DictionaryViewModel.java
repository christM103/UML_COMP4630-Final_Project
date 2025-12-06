package com.mobileapp.defineit;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.MutableLiveData;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DictionaryViewModel extends ViewModel {
    // Get the API
    private final DictionaryApiService dictionaryApiService = RetrofitInstance.getDictionaryApiService();
    // LiveData to hold the result
    private final MutableLiveData<WordResult> searchResult = new MutableLiveData<>();

    public LiveData<WordResult> getWordResult() {
        return searchResult;
    }

    public void searchWord(String word) {
        dictionaryApiService.getWord(word).enqueue(new Callback<List<WordResult>>() {
            @Override
            public void onResponse(Call<List<WordResult>> call, Response<List<WordResult>> response) {
                if (response.isSuccessful() && response.body() != null && !response.body().isEmpty()) {
                    searchResult.setValue(response.body().get(0));
                } else {
                    searchResult.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<List<WordResult>> call, Throwable t) {
                System.out.println("Error:" + t.getMessage());
                searchResult.setValue(null);
            }
        });
    }
}
