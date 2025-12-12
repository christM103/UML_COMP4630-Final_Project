package com.mobileapp.defineit;

// Represents a phonetic information from the API response
public class Phonetic {
    private String audio;
    private String text;

    // gets the audio of the word
    public String getAudio() { return audio; }

    // gets the text of the word
    public String getText() { return text; }
}