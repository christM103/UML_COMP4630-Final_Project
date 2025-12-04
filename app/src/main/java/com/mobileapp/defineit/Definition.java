package com.mobileapp.defineit;

import java.util.List;

public class Definition {
    private String definition;
    private List<String> synonyms;
    private List<String> antonyms;
    private String example;

    public String getDefinition() { return definition; }
    public void setDefinition(String value) { this.definition = value; }

    public List<String> getSynonyms() { return synonyms; }
    public void setSynonyms(List<String> value) { this.synonyms = value; }

    public List<String> getAntonyms() { return antonyms; }
    public void setAntonyms(List<String> value) { this.antonyms = value; }

    public String getExample() { return example; }
    public void setExample(String value) { this.example = value; }
}