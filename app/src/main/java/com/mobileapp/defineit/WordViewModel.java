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
    public void delete(Word word) {
        repository.delete(word);
    }

    // Deletes a word by its word value
    public void deleteByWord(String word) {
        repository.deleteByWord(word);
    }

    // Deletes all words from the database
    public void deleteAll() {
        repository.deleteAll();
    }

    // Returns the number of bookmarked words
    public int getBookmarkCount() {
        return repository.getBookmarkCount();
    }
}
