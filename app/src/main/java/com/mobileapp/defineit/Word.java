package com.mobileapp.defineit;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "bookmarked_words")
public class Word {
    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "word")
    private String word;

    @ColumnInfo(name = "definition")
    private String definition;

    @ColumnInfo(name = "example")
    private String example;

    @ColumnInfo(name = "part_of_speech")
    private String partOfSpeech;

    @ColumnInfo(name = "origin")
    private String origin;

    public Word(@NonNull String word, String definition, String example, String partOfSpeech, String origin) {
        this.word = word;
        this.definition = definition;
        this.example = example;
        this.partOfSpeech = partOfSpeech;
        this.origin = origin;
    }

    @NonNull
    public String getWord() {
        return word;
    }

    public void setWord(@NonNull String word) {
        this.word = word;
    }

    public String getDefinition() {
        return definition;
    }

    public void setDefinition(String definition) {
        this.definition = definition;
    }

    public String getExample() {
        return example;
    }

    public void setExample(String example) {
        this.example = example;
    }

    public String getPartOfSpeech() {
        return partOfSpeech;
    }

    public void setPartOfSpeech(String partOfSpeech) {
        this.partOfSpeech = partOfSpeech;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }
}
