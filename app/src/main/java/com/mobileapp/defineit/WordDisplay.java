package com.mobileapp.defineit;

// Represents a word with its details in a simplified format
public class WordDisplay {
    private String word;
    private String definition;
    private String phonetic;
    private String audioUrl;
    private String synonymsString;
    private String antonymsString;

    // Constructor for WordDisplay
    public WordDisplay(String word, String definition, String phonetic, String audioUrl, String synonyms, String antonyms) {
        this.word = word;
        this.definition = definition;
        this.phonetic = phonetic;
        this.audioUrl = audioUrl;
        this.synonymsString = synonyms;
        this.antonymsString = antonyms;
    }

    // Gets the word
    public String getWord() {
        return word;
    }

    // Gets the definition
    public String getDefinition() {
        return definition;
    }

    // Gets the phonetic text
    public String getPhonetic() {
        return phonetic;
    }

    // Gets the audio URL
    public String getAudioUrl() {
        return audioUrl;
    }

    // Gets the synonyms as a string
    public String getSynonymsString() {
        return synonymsString;
    }

    // Gets the antonyms as a string
    public String getAntonymsString() {
        return antonymsString;
    }

}
