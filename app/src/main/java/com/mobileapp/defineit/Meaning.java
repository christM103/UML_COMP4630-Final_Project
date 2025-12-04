package com.mobileapp.defineit;

import java.util.List;

public class Meaning {
        private String partOfSpeech;
        private Definition[] definitions;
        private List<String> synonyms;
        private List<String> antonyms;

        public String getPartOfSpeech() { return partOfSpeech; }
        public void setPartOfSpeech(String value) { this.partOfSpeech = value; }

        public Definition[] getDefinitions() { return definitions; }
        public void setDefinitions(Definition[] value) { this.definitions = value; }

        public List<String> getSynonyms() { return synonyms; }
        public void setSynonyms(List<String> value) { this.synonyms = value; }

        public List<String> getAntonyms() { return antonyms; }
        public void setAntonyms(List<String> value) { this.antonyms = value; }
}
