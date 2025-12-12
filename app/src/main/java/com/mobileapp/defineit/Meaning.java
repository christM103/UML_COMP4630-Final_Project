package com.mobileapp.defineit;

import java.util.List;

// Represents a words meaning from the API response
public class Meaning {
        private String partOfSpeech;
        private Definition[] definitions;
        private List<String> synonyms;
        private List<String> antonyms;

        // gets the part of speech of the word
        public String getPartOfSpeech() { return partOfSpeech; }

        // gets the list of definitions of the word
        public Definition[] getDefinitions() { return definitions; }

        // get the synonyms of the word
        public List<String> getSynonyms() { return synonyms; }

        // get the antonyms of the word
        public List<String> getAntonyms() { return antonyms; }
}
