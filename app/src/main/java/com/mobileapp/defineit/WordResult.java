package com.mobileapp.defineit;

public class WordResult {
    private String word;
    private Phonetic[] phonetics;
    private Meaning[] meanings;
    private String[] sourceUrls;

    // gets Word
    public String getWord() { return word; }

    // gets all possible phonetic texts
    public Phonetic[] getPhonetics() { return phonetics; }

    // gets all possible meanings
    public Meaning[] getMeanings() { return meanings; }
}