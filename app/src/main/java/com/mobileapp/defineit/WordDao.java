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

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Word word);

    @Delete
    void delete(Word word);

    @Query("DELETE FROM bookmarked_words WHERE word = :word")
    void deleteByWord(String word);

    @Query("SELECT * FROM bookmarked_words ORDER BY word ASC")
    LiveData<List<Word>> getAllBookmarkedWords();

    @Query("SELECT * FROM bookmarked_words WHERE word = :word LIMIT 1")
    LiveData<Word> getWord(String word);

    @Query("SELECT COUNT(*) FROM bookmarked_words")
    int getBookmarkCount();

    @Query("DELETE FROM bookmarked_words")
    void deleteAll();
}
