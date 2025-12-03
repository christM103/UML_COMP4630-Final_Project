package com.mobileapp.defineit;

public class WordResult {
    private String word;
    private Phonetic[] phonetics;
    private Meaning[] meanings;
    private String[] sourceUrls;

    public String getWord() { return word; }
    public void setWord(String value) { this.word = value; }

    public Phonetic[] getPhonetics() { return phonetics; }
    public void setPhonetics(Phonetic[] value) { this.phonetics = value; }

    public Meaning[] getMeanings() { return meanings; }
    public void setMeanings(Meaning[] value) { this.meanings = value; }

    public String[] getSourceUrls() { return sourceUrls; }
    public void setSourceUrls(String[] value) { this.sourceUrls = value; }
}