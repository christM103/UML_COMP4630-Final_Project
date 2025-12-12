package com.mobileapp.defineit;

import java.util.List;

// Represents a definition of a word in the API response
public class Definition {
    private String definition;
    private List<String> synonyms;
    private List<String> antonyms;

    // gets the definition of the word
    public String getDefinition() { return definition; }

    // gets the synonyms of the word
    public List<String> getSynonyms() { return synonyms; }

    // gets the antonyms of the word
    public List<String> getAntonyms() { return antonyms; }
}