package com.mobileapp.defineit;

public class Word {
    private String word;
    private String definition;
    private String example;
    private String partOfSpeech;
    private String origin;


    public Word(String word, String definition, String example, String partOfSpeech, String origin) {
        this.word = word;
        this.definition = definition;
        this.example = example;
        this.partOfSpeech = partOfSpeech;
        this.origin = origin;
    }

    public String word() {
        return word;
    }

    public String definition() {
        return definition;
    }

    public String example() {
        return example;
    }

    public String partOfSpeech() {
        return partOfSpeech;
    }

    public String origin() {
        return origin;
    }
}
