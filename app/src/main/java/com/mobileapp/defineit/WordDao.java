package com.mobileapp.defineit;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface WordDao {

    // Inserts a word into the database
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Word word);

    // Deletes a word from the database
    @Delete
    void delete(Word word);

    // Deletes a word by its name
    @Query("DELETE FROM bookmarked_words WHERE word = :word")
    void deleteByWord(String word);

    // Retrieves all words from the database
    @Query("SELECT * FROM bookmarked_words ORDER BY word ASC")
    LiveData<List<Word>> getAllBookmarkedWords();

    // Retrieves a word by the word's name
    @Query("SELECT * FROM bookmarked_words WHERE word = :word LIMIT 1")
    LiveData<Word> getWord(String word);

    // Retrieves the count of bookmarked words
    @Query("SELECT COUNT(*) FROM bookmarked_words")
    int getBookmarkCount();

    // Deletes all words from the database
    @Query("DELETE FROM bookmarked_words")
    void deleteAll();
}
