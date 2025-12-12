package com.mobileapp.defineit;

public class WordDisplay {
    private String word;
    private String definition;
    private String phonetic;
    private String audioUrl;
    private String synonymsString;
    private String antonymsString;

    public WordDisplay(String word, String definition, String phonetic, String audioUrl, String synonyms, String antonyms) {
        this.word = word;
        this.definition = definition;
        this.phonetic = phonetic;
        this.audioUrl = audioUrl;
        this.synonymsString = synonyms;
        this.antonymsString = antonyms;
    }

    public String getWord() {
        return word;
    }

    public String getDefinition() {
        return definition;
    }

    public String getPhonetic() {
        return phonetic;
    }

    public String getAudioUrl() {
        return audioUrl;
    }

    public String getSynonymsString() {
        return synonymsString;
    }

    public String getAntonymsString() {
        return antonymsString;
    }

}
