package com.mobileapp.defineit;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.mobileapp.defineit.databinding.FragmentSearchHistBinding;

import java.util.ArrayList;
import java.util.List;

public class SearchHistoryFragment extends Fragment {
    FragmentSearchHistBinding binding;

    // FIX: Initialize historyList to an empty ArrayList to prevent NullPointerExceptions
    private List<String> historyList = new ArrayList<>();
    private HistoryAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the correct layout binding
        binding = FragmentSearchHistBinding.inflate(inflater, container, false);

        // 1. Initialize RecyclerView
        binding.historyRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        // 2. Initialize Adapter and Click Listener
        adapter = new HistoryAdapter(new HistoryAdapter.OnHistoryClickListener() {
            // When search is clicked navigates to word detail and passes word
            @Override
            public void onSearchClick(String word) {
                // Action: Navigate to WordDetailFragment
                Bundle bundle = new Bundle();
                bundle.putString("word", word);

                NavController navController = Navigation.findNavController(binding.getRoot());

                // Pop the current fragment from the back stack
                navController.popBackStack();


                navController.navigate(R.id.wordDetailFragment, bundle);
            }

            // removes history item when delete button is clicked
            @Override
            public void onDeleteClick(String word) {
                // Action: Delete a single item from the history file
                SearchHistoryManager.removeWord(requireContext(), word);
                Toast.makeText(requireContext(), "Deleted: " + word, Toast.LENGTH_SHORT).show();
                refreshHistory();
            }
        });
        binding.historyRecyclerView.setAdapter(adapter);

        // 3. Set Clear All Button Listener
        binding.clearHistoryButton.setOnClickListener(v -> {
            SearchHistoryManager.clearHistory(requireContext());
            refreshHistory();
            Toast.makeText(requireContext(), "Search history cleared", Toast.LENGTH_SHORT).show();
        });

        // Load initial data and set up empty state
        refreshHistory();

        return binding.getRoot();
    }

    // Refresh the history list when the fragment is resumed
    @Override
    public void onResume() {
        super.onResume();
        refreshHistory();
    }

    // Refresh the history list and update the UI
    private void refreshHistory() {
        // Load data directly from the utility class
        historyList = SearchHistoryManager.getHistory(requireContext());

        // Set data on the adapter (Pass a new ArrayList for thread safety/reference break)
        adapter.setHistory(new ArrayList<>(historyList));

        updateEmptyState();
    }

    // if history is empty show empty state, else show history
    private void updateEmptyState() {
        if (historyList.isEmpty()) {
            binding.emptyHistoryText.setVisibility(View.VISIBLE);
            binding.historyRecyclerView.setVisibility(View.GONE);
            binding.clearHistoryButton.setVisibility(View.GONE);
        } else {
            binding.emptyHistoryText.setVisibility(View.GONE);
            binding.historyRecyclerView.setVisibility(View.VISIBLE);
            binding.clearHistoryButton.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}