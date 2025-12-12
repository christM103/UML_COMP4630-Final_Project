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

    // holds a word with its details for the database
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

    // gets the word
    @NonNull
    public String getWord() {
        return word;
    }

    // gets the definition
    public String getDefinition() {
        return definition;
    }

    // gets the example
    public String getExample() {
        return example;
    }

    // gets the part of speech
    public String getPartOfSpeech() {
        return partOfSpeech;
    }

    // gets the origin
    public String getOrigin() {
        return origin;
    }

    // gets the phonetic text
    public String getPhonetic() {
        return phonetic;
    }

    // gets the synonyms
    public String getSynonyms() {
        return synonyms;
    }

    // gets the antonyms
    public String getAntonyms() {
        return antonyms;
    }

}
