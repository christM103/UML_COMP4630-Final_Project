package com.mobileapp.defineit;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

public class WordViewModel extends AndroidViewModel {
    private WordRepository repository;
    private LiveData<List<Word>> allBookmarkedWords;

    public WordViewModel(@NonNull Application application) {
        super(application);
        repository = new WordRepository(application);
        allBookmarkedWords = repository.getAllBookmarkedWords();
    }

    public LiveData<List<Word>> getAllBookmarkedWords() {
        return allBookmarkedWords;
    }

    public LiveData<Word> getWord(String word) {
        return repository.getWord(word);
    }

    public void insert(Word word) {
        repository.insert(word);
    }

    public void delete(Word word) {
        repository.delete(word);
    }

    public void deleteByWord(String word) {
        repository.deleteByWord(word);
    }

    public void deleteAll() {
        repository.deleteAll();
    }

    public int getBookmarkCount() {
        return repository.getBookmarkCount();
    }
}
