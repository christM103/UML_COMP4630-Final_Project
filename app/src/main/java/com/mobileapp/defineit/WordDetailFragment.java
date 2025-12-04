package com.mobileapp.defineit;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.mobileapp.defineit.databinding.FragmentWordDetailBinding;

import java.util.List;

public class WordDetailFragment extends Fragment {
    FragmentWordDetailBinding binding;
    DictionaryViewModel viewModel;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentWordDetailBinding.inflate(inflater, container, false);

        viewModel = new ViewModelProvider(this).get(DictionaryViewModel.class);

        if (getArguments() != null) {
            String word = getArguments().getString("word");

            if (word != null) {
                binding.wordText.setText(word);
                viewModel.searchWord(word);
            }
        }

        binding.searchButton.setOnClickListener(v -> {
            String inputWord = binding.searchEditText.getText().toString().trim();

            if (!inputWord.isEmpty()) {
                binding.wordText.setText(inputWord);
                viewModel.searchWord(inputWord);
            } else {
                binding.searchEditText.setError("Please enter a word");
            }
        });

        binding.audioButton.setOnClickListener(v -> {

        });

        viewModel.getWordResult().observe(getViewLifecycleOwner(), result -> {
            displayWordData(result);
        });

        return binding.getRoot();
    }

    private void displayWordData(WordResult result) {
        if (result != null && result.getMeanings() != null && result.getMeanings().length > 0) {
            // Display the first definition from the first meaning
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
            displayPhonetic(phonetic);
            displayDefintion(definition.toString());
            displaySynonyms(synonyms.toString());
            displayAntonyms(antonyms.toString());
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

    private String findPhoneticText(Phonetic[] phonetics) {
        if (phonetics == null) return null;

        for (Phonetic p : phonetics) {
            if (p.getText() != null && !p.getText().isEmpty()) {
                return p.getText(); // Return the first one that has text
            }
        }
        return null; // None found
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}