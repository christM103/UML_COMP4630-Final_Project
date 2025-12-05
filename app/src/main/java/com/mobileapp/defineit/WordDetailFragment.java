package com.mobileapp.defineit;

import android.media.MediaPlayer;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.google.android.material.snackbar.Snackbar;
import com.mobileapp.defineit.databinding.FragmentWordDetailBinding;

import java.io.IOException;
import java.util.List;

public class WordDetailFragment extends Fragment {
    FragmentWordDetailBinding binding;
    DictionaryViewModel viewModel;

    private MediaPlayer mp;
    private String audioUrl = null;
    private boolean isBookmarked = false;



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentWordDetailBinding.inflate(inflater, container, false);

        // Initialize the ViewModel
        viewModel = new ViewModelProvider(this).get(DictionaryViewModel.class);

        // Get the word from the arguments
        if (getArguments() != null) {
            String word = getArguments().getString("word");
            if (word != null) {
                viewModel.searchWord(word);
            }
        }

        // Search for the word when the search button is clicked
        binding.searchButton.setOnClickListener(v -> {
            String inputWord = binding.searchEditText.getText().toString().trim();

            if (!inputWord.isEmpty()) {
                viewModel.searchWord(inputWord);
                binding.searchEditText.setText("");

            } else {
                binding.searchEditText.setError("Please enter a word");
            }

            // Clear the search box
        });

        // Play audio when the button is clicked
        binding.audioButton.setOnClickListener(v -> {
            playAudio();
        });

        binding.bookmarkButton.setOnClickListener(v-> {
            if (!isBookmarked) {
                binding.bookmarkButton.setImageResource(R.drawable.star_on);
                isBookmarked = true;
            } else {
                binding.bookmarkButton.setImageResource(R.drawable.star_off);
                isBookmarked = false;
            }
            // This is where the word gets bookmarked
        });

        viewModel.getWordResult().observe(getViewLifecycleOwner(), result -> {
            if (result == null) {
                displayWordData(null);
            }
            displayWordData(result);
            audioUrl = findPhoneticAudio(result.getPhonetics());
        });

        return binding.getRoot();
    }

    private void displayWordData(WordResult result) {
        if (result != null && result.getMeanings() != null && result.getMeanings().length > 0) {
            // Display the first definition from the first meaning
            String word = result.getWord();
            String phonetic = findPhoneticText(result.getPhonetics());
            StringBuilder definition = new StringBuilder();
            StringBuilder synonyms = new StringBuilder();
            StringBuilder antonyms = new StringBuilder();

            int defintionCount = 1;
            for (Meaning meaning : result.getMeanings()) {
                if (meaning.getDefinitions() != null) {
                    for (Definition d : meaning.getDefinitions()) {
                        definition.append(defintionCount)
                                .append(". ")
                                .append(d.getDefinition())
                                .append("\n\n");
                        defintionCount++;

                        for (String s : meaning.getSynonyms()) {
                            synonyms.append("- ").append(s).append("\n");
                        }

                        for (String a : meaning.getAntonyms()) {
                            antonyms.append("- ").append(a).append("\n");
                        }
                    }
                }
            }

            // Display the data
            displayWord(word);
            displayPhonetic(phonetic);
            displayDefintion(definition.toString());
            displaySynonyms(synonyms.toString());
            displayAntonyms(antonyms.toString());
        }
    }

    private void displayWord(String word) {
        if (word != null) {
            binding.wordText.setText(word);
        } else {
            binding.wordText.setText("No word found.");
        }
    }

    private void displayDefintion(String definition) {
        if (definition != null) {
            binding.definitionText.setText(definition);
        } else {
            binding.definitionText.setText("No definition found.");
        }
    }

    private void displayPhonetic(String phonetic) {
        if (phonetic != null) {
            binding.phoneticText.setText(phonetic);
        } else {
            binding.phoneticText.setText("No phonetic found.");
        }
    }

    private void displaySynonyms(String synonyms) {
        if (synonyms != null && !synonyms.isEmpty()) {
            binding.synonymsText.setText(synonyms.toString());
        } else {
            binding.synonymsText.setText("No synonyms found.");
        }
    }

    private void displayAntonyms(String antonyms) {
        if (antonyms != null && !antonyms.isEmpty()) {
            binding.antonymsText.setText(antonyms.toString());
        } else {
            binding.antonymsText.setText("No antonyms found.");
        }
    }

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

    private String findPhoneticText(Phonetic[] phonetics) {
        if (phonetics == null) return null;

        for (Phonetic p : phonetics) {
            if (p.getText() != null && !p.getText().isEmpty()) {
                return p.getText(); // Return the first one that has text
            }
        }
        return null; // None found
    }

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