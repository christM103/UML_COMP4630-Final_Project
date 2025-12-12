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

    @ColumnInfo(name = "phonetic")
    private String phonetic;

    @ColumnInfo(name = "synonyms")
    private String synonyms;

    @ColumnInfo(name = "antonyms")
    private String antonyms;

    public Word(@NonNull String word, String definition, String example, String partOfSpeech, String origin, String phonetic, String synonyms, String antonyms) {
        this.word = word;
        this.definition = definition;
        this.example = example;
        this.partOfSpeech = partOfSpeech;
        this.origin = origin;
        this.phonetic = phonetic;
        this.synonyms = synonyms;
        this.antonyms = antonyms;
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

    public String getPhonetic() {
        return phonetic;
    }

    public void setPhonetic(String phonetic) {
        this.phonetic = phonetic;
    }

    public String getSynonyms() {
        return synonyms;
    }

    public void setSynonyms(String synonyms) {
        this.synonyms = synonyms;
    }

    public String getAntonyms() {
        return antonyms;
    }

    public void setAntonyms(String antonyms) {
        this.antonyms = antonyms;
    }
}
