package com.mobileapp.defineit;

import android.app.Activity;
import android.media.MediaPlayer;
import android.os.Bundle;

import androidx.annotation.NonNull;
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

public class WordDetailFragment extends Fragment {
    FragmentWordDetailBinding binding;
    DictionaryViewModel viewModel;
    BookmarkViewModel bookmarkViewModel;
    private MediaPlayer mp;
    WordDisplay displayModel;
    private boolean isBookmarked = false;

    private String currentSearchedWord;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentWordDetailBinding.inflate(inflater, container, false);

        // Initialize the ViewModels (scoped to Activity so they survive fragment recreation)
        viewModel = new ViewModelProvider(requireActivity()).get(DictionaryViewModel.class);
        bookmarkViewModel = new ViewModelProvider(requireActivity()).get(BookmarkViewModel.class);

        String wordFromArgs = null;
        if (getArguments() != null) {
            wordFromArgs = getArguments().getString("word");
        }

        // Get the word from the arguments and search only if ViewModel doesn't have a result
        if (wordFromArgs != null) {
            currentSearchedWord = wordFromArgs;
            viewModel.searchWord(wordFromArgs);
            setArguments(null);
        }

        // Observe the result from the ViewModel
        viewModel.getWordResult().observe(getViewLifecycleOwner(), result -> {
            if (result != null) {
                // Add to history
                if (currentSearchedWord != null) {
                    SearchHistoryManager.addWord(requireContext(), currentSearchedWord);
                }

                // Adapt the result to a WordDisplay and update the UI
                displayModel = WordAdapter.adaptToWordDisplay(result);
                updateUI(displayModel);

                binding.searchEditText.setText("");
                binding.searchEditText.setError(null);
                hideKeyboard();

                // Check if this word is bookmarked
                checkBookmarkStatus(displayModel.getWord());
            } else {
                // check if the word is in the bookmark database
                if (currentSearchedWord != null) {
                    checkOfflineBookmark(currentSearchedWord);
                } else {
                    binding.searchEditText.setError("Word not found");
                }
            }
        });

        // Search for the word when the search button is clicked
        binding.searchButton.setOnClickListener(v -> {
            // Get the word from the search box
            String inputWord = binding.searchEditText.getText().toString().trim();

            // Search for the word
            if (!inputWord.isEmpty()) {
                currentSearchedWord = inputWord;
                viewModel.searchWord(inputWord);

            } else {
                binding.searchEditText.setError("Please enter a word");
            }
        });

        // Play audio when the button is clicked
        binding.audioButton.setOnClickListener(v -> playAudio(displayModel.getAudioUrl()));

        // Bookmark the word when the button is clicked
        binding.bookmarkButton.setOnClickListener(v-> toggleBookmark(displayModel));

        return binding.getRoot();
    }

    // Toggle the bookmark state
    private void toggleBookmark(WordDisplay model) {
        if (!isBookmarked) {
            Word bookmarkWord = new Word(
                    model.getWord(),
                model.getDefinition() != null ? model.getDefinition() : "",
                null,
                null,
                null,
                model.getPhonetic(),
                model.getSynonymsString(),
                model.getAntonymsString()
            );

            // Add bookmark to database
            bookmarkViewModel.insert(bookmarkWord);

            binding.bookmarkButton.setImageResource(R.drawable.star_on);
            isBookmarked = true;
            Toast.makeText(getContext(), "Word bookmarked", Toast.LENGTH_SHORT).show();
        } else {
            // Remove bookmark from database
            bookmarkViewModel.deleteByWord(model.getWord());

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
            binding.bookmarkButton.setImageResource(isBookmarked? R.drawable.star_on : R.drawable.star_off);
        });
    }

    // Check if the word is in the bookmark database
    private void checkOfflineBookmark(String word) {
        bookmarkViewModel.getWord(word).observe(getViewLifecycleOwner(), bookmarkedWord -> {
            if (bookmarkedWord != null) {
                // Display saved offline data
                displayModel = WordAdapter.adaptToWordDisplay(bookmarkedWord);
                updateUI(displayModel);
                binding.searchEditText.setError(null);
                Toast.makeText(getContext(), "Displaying saved offline data.", Toast.LENGTH_SHORT).show();
            } else {
                binding.searchEditText.setError("Word not found.");
            }
        });
    }

    // Hide the keyboard
    private void hideKeyboard() {
        View view = requireActivity().getCurrentFocus();
        if (view != null) {
            InputMethodManager imm = (InputMethodManager) requireActivity().getSystemService(Activity.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    // Update the UI based on the result
    private void updateUI(WordDisplay model) {
        if (model == null) return;

        // Display Word
        String word = model.getWord();
        binding.wordText.setText(word != null? word : "No word found");

        // Display Definition
        String definition = model.getDefinition();
        binding.definitionText.setText(definition != null? definition : "No definition found");

        // Display Phonetic
        String phonetic = model.getPhonetic();
        binding.phoneticText.setText(phonetic != null? phonetic : "No phonetic found");

        // Display synonyms
        String synonyms = model.getSynonymsString();
        binding.synonymsText.setText(synonyms != null? synonyms : "No synonyms found");

        // Display antonyms
        String antonyms = model.getAntonymsString();
        binding.antonymsText.setText(antonyms != null? antonyms : "No antonyms found");
    }

    // Play phonetic audio
    private void playAudio(String audioUrl) {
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
    public void onPause() {
        super.onPause();
        // Release the MediaPlayer when the fragment is paused
        if (mp != null) {
            mp.stop();
            mp.release();
            mp = null;
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // Release the MediaPlayer when the fragment is destroyed
        if (mp != null) {
            mp.release();
            mp = null;
        }
        binding = null;
    }
}