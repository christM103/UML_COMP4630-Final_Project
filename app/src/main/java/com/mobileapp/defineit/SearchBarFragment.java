package com.mobileapp.defineit;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.mobileapp.defineit.databinding.FragmentSearchBarBinding;

public class SearchBarFragment extends Fragment {
    FragmentSearchBarBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentSearchBarBinding.inflate(inflater, container, false);

        binding.searchButton.setOnClickListener(v -> {
            String inputWord = binding.searchBar.getText().toString().trim();

            // Search for the word
            if (!inputWord.isEmpty()) {
                // passes word to word detail fragment
                Bundle bundle = new Bundle();
                bundle.putString("word", inputWord);

                NavController navController = Navigation.findNavController(v);
                navController.popBackStack();
                navController.navigate(R.id.wordDetailFragment, bundle);
            } else {
                binding.searchBar.setError("Please enter a word");
            }
        });

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}