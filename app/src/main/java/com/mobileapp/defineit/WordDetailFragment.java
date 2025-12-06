package com.mobileapp.defineit;

import android.app.Activity;
import android.media.MediaPlayer;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;

import com.google.android.material.snackbar.Snackbar;
import com.mobileapp.defineit.databinding.FragmentWordDetailBinding;

import java.io.IOException;
import java.util.List;

public class WordDetailFragment extends Fragment {
    FragmentWordDetailBinding binding;
    DictionaryViewModel viewModel;
    BookmarkViewModel bookmarkViewModel;
    private MediaPlayer mp;
    private String audioUrl = null;
    private boolean isBookmarked = false;


    String word;
    String phonetic;
    StringBuilder definition;
    StringBuilder synonyms;
    StringBuilder antonyms;



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentWordDetailBinding.inflate(inflater, container, false);

        // Initialize the ViewModels (scoped to Activity so they survive fragment recreation)
        viewModel = new ViewModelProvider(requireActivity()).get(DictionaryViewModel.class);
        bookmarkViewModel = new ViewModelProvider(requireActivity()).get(BookmarkViewModel.class);

        // Get the word from the arguments and search only if ViewModel doesn't have a result
        if (getArguments() != null && viewModel.getWordResult().getValue() == null) {
            String word = getArguments().getString("word");
            if (word != null) {
                viewModel.searchWord(word);
            }
        }

        // Observe the result from the ViewModel
        viewModel.getWordResult().observe(getViewLifecycleOwner(), result -> {
            if (result != null) {
                updateWordData(result);
                updateUI();

                audioUrl = findPhoneticAudio(result.getPhonetics());

                binding.searchEditText.setText("");
                binding.searchEditText.setError(null);
                hideKeyboard();

                // Check if this word is bookmarked
                checkBookmarkStatus(word);
            } else {
                binding.searchEditText.setError("Word not found");
            }
        });

        // Search for the word when the search button is clicked
        binding.searchButton.setOnClickListener(v -> {
            // Get the word from the search box
            String inputWord = binding.searchEditText.getText().toString().trim();

            // Search for the word
            if (!inputWord.isEmpty()) {
                viewModel.searchWord(inputWord);
            } else {
                binding.searchEditText.setError("Please enter a word");
            }
        });

        // Play audio when the button is clicked
        binding.audioButton.setOnClickListener(v -> playAudio());

        // Bookmark the word when the button is clicked
        binding.bookmarkButton.setOnClickListener(v-> toggleBookmark());

        return binding.getRoot();
    }

    // Toggle the bookmark state
    private void toggleBookmark() {
        if (!isBookmarked) {
            // Add bookmark to database
            Word bookmarkWord = new Word(
                word,
                definition != null ? definition.toString() : "",
                null,  // example
                null,  // partOfSpeech
                null   // origin
            );
            bookmarkViewModel.insert(bookmarkWord);

            binding.bookmarkButton.setImageResource(R.drawable.star_on);
            isBookmarked = true;
            Toast.makeText(getContext(), "Word bookmarked", Toast.LENGTH_SHORT).show();
        } else {
            // Remove bookmark from database
            bookmarkViewModel.deleteByWord(word);

            binding.bookmarkButton.setImageResource(R.drawable.star_off);
            isBookmarked = false;
            Toast.makeText(getContext(), "Bookmark removed", Toast.LENGTH_SHORT).show();
        }
    }

    // Check if the current word is bookmarked
    private void checkBookmarkStatus(String word) {
        if (word == null) return;

        bookmarkViewModel.getWord(word).observe(getViewLifecycleOwner(), bookmarkedWord -> {
            isBookmarked = (bookmarkedWord != null);
            if (isBookmarked) {
                binding.bookmarkButton.setImageResource(R.drawable.star_on);
            } else {
                binding.bookmarkButton.setImageResource(R.drawable.star_off);
            }
        });
    }

    // Hide the keyboard
    private void hideKeyboard() {
        View view = getActivity().getCurrentFocus();
        if (view != null) {
            InputMethodManager imm = (InputMethodManager) getActivity().getSystemService(Activity.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }

    }

    // update the word data
    private void updateWordData(WordResult result) {
        if (result != null && result.getMeanings() != null) {
            word = result.getWord();
            phonetic = findPhoneticText(result.getPhonetics());

            definition = new StringBuilder();
            synonyms = new StringBuilder();
            antonyms = new StringBuilder();

            // 1. Create Sets to hold unique words (LinkedHashSet keeps them in order)
            java.util.Set<String> uniqueSynonyms = new java.util.LinkedHashSet<>();
            java.util.Set<String> uniqueAntonyms = new java.util.LinkedHashSet<>();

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

            // Build the Final Strings from the Unique Sets
            for (String s : uniqueSynonyms) {
                synonyms.append("- ").append(s).append("\n");
            }

            for (String a : uniqueAntonyms) {
                antonyms.append("- ").append(a).append("\n");
            }
        }
    }

    // Update the UI based on the result
    private void updateUI() {
        displayWord(word);
        displayPhonetic(phonetic);
        displayDefintion(definition.toString());
        displaySynonyms(synonyms.toString());
        displayAntonyms(antonyms.toString());
    }

    // Display the word
    private void displayWord(String word) {
        if (word != null) {
            binding.wordText.setText(word);
        } else {
            binding.wordText.setText("No word found.");
        }
    }

    // Display the definition
    private void displayDefintion(String definition) {
        if (definition != null) {
            binding.definitionText.setText(definition);
        } else {
            binding.definitionText.setText("No definition found.");
        }
    }

    // Finds the first phonetic text that has text
    private String findPhoneticText(Phonetic[] phonetics) {
        if (phonetics == null) return null;

        for (Phonetic p : phonetics) {
            if (p.getText() != null && !p.getText().isEmpty()) {
                return p.getText(); // Return the first one that has text
            }
        }
        return null; // None found
    }

    // Display the phonetic text
    private void displayPhonetic(String phonetic) {
        if (phonetic != null) {
            binding.phoneticText.setText(phonetic);
        } else {
            binding.phoneticText.setText("No phonetic found.");
        }
    }

    // Display synonyms of the word
    private void displaySynonyms(String synonyms) {
        if (synonyms != null && !synonyms.isEmpty()) {
            binding.synonymsText.setText(synonyms.toString());
        } else {
            binding.synonymsText.setText("No synonyms found.");
        }
    }

    // Display antonyms of the word

    private void displayAntonyms(String antonyms) {
        if (antonyms != null && !antonyms.isEmpty()) {
            binding.antonymsText.setText(antonyms.toString());
        } else {
            binding.antonymsText.setText("No antonyms found.");
        }
    }

    // Finds the first phonetic audio that has audio
    private String findPhoneticAudio(Phonetic[] phonetics) {
        if (phonetics != null) {
            for (Phonetic p : phonetics) {
                if (p.getAudio() != null && !p.getAudio().isEmpty()) {
                    return p.getAudio();
                }
            }
        }
        return null;
    }

    // Play phonetic audio
    private void playAudio() {
        // Check if audio is available
        if (audioUrl == null || audioUrl.isEmpty()) {
            Toast.makeText(getContext(), "No audio available", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            // Release the previous MediaPlayer instance
            if (mp != null) {
                mp.stop();
                mp.release();
            }

            // Create a new MediaPlayer instance
            mp = new MediaPlayer();

            // Set the data source and prepare the player
            mp.setDataSource(audioUrl);

            // Play the audio
            mp.setOnPreparedListener(mp1 -> mp.start());
            mp.prepareAsync();
        } catch (IOException e) {
            e.printStackTrace();
            Snackbar.make(binding.getRoot(), "Error playing audio", Snackbar.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();

        // Release the MediaPlayer
        if (mp != null) {
            mp.release();
            mp = null;
        }

        // Clear the binding reference (to avoid memory leaks)
        binding = null;
    }
}