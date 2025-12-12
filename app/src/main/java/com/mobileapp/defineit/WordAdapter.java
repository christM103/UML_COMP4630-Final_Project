package com.mobileapp.defineit;

import java.util.LinkedHashSet;
import java.util.Set;

public class WordAdapter {
    // Finds the first phonetic text that has text
    private static String findPhoneticText(Phonetic[] phonetics) {
        if (phonetics == null) return null;

        for (Phonetic p : phonetics) {
            if (p.getText() != null && !p.getText().isEmpty()) {
                return p.getText(); // Return the first one that has text
            }
        }
        return null; // None found
    }

    // Finds the first phonetic audio that has audio
    private static String findPhoneticAudio(Phonetic[] phonetics) {
        if (phonetics != null) {
            for (Phonetic p : phonetics) {
                if (p.getAudio() != null && !p.getAudio().isEmpty()) {
                    return p.getAudio();
                }
            }
        }
        return null;
    }

    // Adapts the WordResult(from the API) to a WordDisplay
    public static WordDisplay adaptToWordDisplay(WordResult result) {
        if (result == null || result.getMeanings() == null) {
            return null;
        }

        // Get the word and phonetic text
        String word = result.getWord();
        String phonetic = findPhoneticText(result.getPhonetics());

        StringBuilder definition = new StringBuilder();
        StringBuilder synonyms = new StringBuilder();
        StringBuilder antonyms = new StringBuilder();

        // 1. Create Sets to hold unique words (LinkedHashSet keeps them in order)
        Set<String> uniqueSynonyms = new LinkedHashSet<>();
        Set<String> uniqueAntonyms = new LinkedHashSet<>();

        int defintionCount = 1;

        for (Meaning meaning : result.getMeanings()) {

            // Get synonyms
            if (meaning.getSynonyms() != null) {
                uniqueSynonyms.addAll(meaning.getSynonyms());
            }

            // Get antonyms
            if (meaning.getAntonyms() != null) {
                uniqueAntonyms.addAll(meaning.getAntonyms());
            }

            // Get part of speech
            if (meaning.getDefinitions() != null) {
                if (meaning.getPartOfSpeech() != null) {
                    definition.append("\n").append(meaning.getPartOfSpeech().toUpperCase()).append("\n");
                }

                // Get definitions
                for (Definition d : meaning.getDefinitions()) {
                    definition.append(defintionCount)
                            .append(". ")
                            .append(d.getDefinition())
                            .append("\n\n");
                    defintionCount++;

                    // Get synonyms
                    if (d.getSynonyms() != null) {
                        uniqueSynonyms.addAll(d.getSynonyms());
                    }

                    // Get antonyms
                    if (d.getAntonyms() != null) {
                        uniqueAntonyms.addAll(d.getAntonyms());
                    }
                }
            }
        }

        // Build the Final Strings from the Unique synonyms
        for (String s : uniqueSynonyms) {
            synonyms.append("- ").append(s).append("\n");
        }

        // Build the Final Strings from the Unique antonyms
        for (String a : uniqueAntonyms) {
            antonyms.append("- ").append(a).append("\n");
        }

        return new WordDisplay(
                result.getWord(),
                definition.toString().trim(),
                findPhoneticText(result.getPhonetics()),
                findPhoneticAudio(result.getPhonetics()),
                synonyms.toString().trim(),
                antonyms.toString().trim()
        );
    }

    // Adapts the Word(from the database) to a WordDisplay
    public static WordDisplay adaptToWordDisplay(Word word) {
        return new WordDisplay(
                word.getWord(),
                word.getDefinition(),
                word.getPhonetic(),
                null,
                word.getSynonyms(),
                word.getAntonyms()
        );

    }
}
