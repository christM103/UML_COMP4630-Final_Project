package com.mobileapp.defineit;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;

// WordRepository handles all database operations
public class WordRepository {
    private WordDao wordDao;
    private LiveData<List<Word>> allBookmarkedWords;

    // constructs a WordRepository object
    public WordRepository(Application application) {
        AppDatabase database = AppDatabase.getDatabase(application);
        wordDao = database.wordDao();
        allBookmarkedWords = wordDao.getAllBookmarkedWords();
    }

    public LiveData<List<Word>> getAllBookmarkedWords() {
        return allBookmarkedWords;
    }

    public LiveData<Word> getWord(String word) {
        return wordDao.getWord(word);
    }

    // Inserts a word into the database
    public void insert(Word word) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            wordDao.insert(word);
        });
    }

    // Deletes a word from the database
    public void delete(Word word) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            wordDao.delete(word);
        });
    }

    // Deletes a word by its word value
    public void deleteByWord(String word) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            wordDao.deleteByWord(word);
        });
    }

    // Deletes all words from the database
    public void deleteAll() {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            wordDao.deleteAll();
        });
    }

    // Returns the number of bookmarked words
    public int getBookmarkCount() {
        return wordDao.getBookmarkCount();
    }
}
