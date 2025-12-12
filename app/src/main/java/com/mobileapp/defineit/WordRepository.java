package com.mobileapp.defineit;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;

public class WordRepository {
    private WordDao wordDao;
    private LiveData<List<Word>> allBookmarkedWords;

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

    public void insert(Word word) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            wordDao.insert(word);
        });
    }

    public void delete(Word word) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            wordDao.delete(word);
        });
    }

    public void deleteByWord(String word) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            wordDao.deleteByWord(word);
        });
    }

    public void deleteAll() {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            wordDao.deleteAll();
        });
    }

    public int getBookmarkCount() {
        return wordDao.getBookmarkCount();
    }
}
