package com.mobileapp.defineit;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

public class BookmarkViewModel extends AndroidViewModel {
    private WordRepository repository;
    private LiveData<List<Word>> allBookmarkedWords;

    public BookmarkViewModel(@NonNull Application application) {
        super(application);
        repository = new WordRepository(application);
        allBookmarkedWords = repository.getAllBookmarkedWords();
    }

    // Gets all the bookmarked words
    public LiveData<List<Word>> getAllBookmarkedWords() {
        return allBookmarkedWords;
    }

    // Gets a specific word by its name
    public LiveData<Word> getWord(String word) {
        return repository.getWord(word);
    }

    // Inserts word into the database
    public void insert(Word word) {
        repository.insert(word);
    }

    // Deletes word from the database
    public void deleteByWord(String word) {
        repository.deleteByWord(word);
    }

    public void deleteAll() {
        repository.deleteAll();
    }
}
