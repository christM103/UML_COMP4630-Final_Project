package com.mobileapp.defineit;

public class Definition {
    private String definition;
    private String[] synonyms;
    private String[] antonyms;
    private String example;

    public String getDefinition() { return definition; }
    public void setDefinition(String value) { this.definition = value; }

    public Object[] getSynonyms() { return synonyms; }
    public void setSynonyms(String[] value) { this.synonyms = value; }

    public String[] getAntonyms() { return antonyms; }
    public void setAntonyms(String[] value) { this.antonyms = value; }

    public String getExample() { return example; }
    public void setExample(String value) { this.example = value; }
}