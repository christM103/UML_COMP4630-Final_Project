package com.mobileapp.defineit;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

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
            String definition = result.getMeanings()[0].getDefinitions()[0].getDefinition();
            String phonetic = result.getPhonetics()[0].getText();
            List<String> synonyms = result.getMeanings()[0].getDefinitions()[0].getSynonyms();
            List<String> antonyms = result.getMeanings()[0].getDefinitions()[0].getAntonyms();

            // Display the data
            displayPhonetic(phonetic);
            displayDefintion(definition);
            displaySynonyms(synonyms);
            displayAntonyms(antonyms);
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

    private void displaySynonyms(List<String> synonyms) {
        if (synonyms != null && !synonyms.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (String synonym : synonyms) {
                sb.append(synonym).append("\n");
            }
            binding.synonymsText.setText(sb.toString());
        } else {
            binding.synonymsText.setText("No synonyms found.");
        }
    }

    private void displayAntonyms(List<String> antonyms) {
        if (antonyms != null && !antonyms.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (String antonym : antonyms) {
                sb.append(antonyms).append("\n");
            }
            binding.antonymsText.setText(sb.toString());
        } else {
            binding.antonymsText.setText("No antonyms found.");
        }
    }



    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}