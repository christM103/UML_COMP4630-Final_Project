package com.mobileapp.defineit;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.mobileapp.defineit.databinding.FragmentBookmarkBinding;

import java.util.List;

public class BookmarkFragment extends Fragment {
    FragmentBookmarkBinding binding;
    private BookmarkViewModel bookmarkViewModel;
    private BookmarkAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentBookmarkBinding.inflate(inflater, container, false);

        bookmarkViewModel = new ViewModelProvider(requireActivity()).get(BookmarkViewModel.class);

        binding.bookmarksRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new BookmarkAdapter(new BookmarkAdapter.OnBookmarkClickListener() {
            @Override
            public void onSearchClick(Word word) {
                Bundle bundle = new Bundle();
                bundle.putString("word", word.getWord());
                NavController navController = Navigation.findNavController(binding.getRoot());

                // Pop the current fragment from the back stack
                navController.popBackStack();

                // Navigate to WordDetailFragment
                navController.navigate(R.id.wordDetailFragment, bundle);
            }

            @Override
            public void onDeleteClick(Word word) {
                bookmarkViewModel.deleteByWord(word.getWord());
            }
        });
        binding.bookmarksRecyclerView.setAdapter(adapter);

        bookmarkViewModel.getAllBookmarkedWords().observe(getViewLifecycleOwner(), words -> {
            if (words != null) {
                adapter.setBookmarks(words);
            }

            updateEmptyState(words);
        });

        return binding.getRoot();
    }

    private void updateEmptyState(List<Word> bookmarks) {
        if (bookmarks == null || bookmarks.isEmpty()) {
            binding.emptyBookmarkText.setVisibility(View.VISIBLE);
            binding.bookmarksRecyclerView.setVisibility(View.GONE);
        } else {
            binding.emptyBookmarkText.setVisibility(View.GONE);
            binding.bookmarksRecyclerView.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}