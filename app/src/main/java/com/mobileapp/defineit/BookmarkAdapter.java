package com.mobileapp.defineit;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class BookmarkAdapter extends RecyclerView.Adapter<BookmarkAdapter.BookmarkViewHolder> {

    private List<Word> bookmarks = new ArrayList<>();
    private OnBookmarkClickListener listener;

    // Interface for handling bookmark click events
    public interface OnBookmarkClickListener {
        void onSearchClick(Word word);
        void onDeleteClick(Word word);
    }

    public BookmarkAdapter(OnBookmarkClickListener listener) {
        this.listener = listener;
    }

    // ViewHolder implementation
    @NonNull
    @Override
    public BookmarkViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.bookmark_item, parent, false);
        return new BookmarkViewHolder(view);
    }

    // ViewHolder binding
    @Override
    public void onBindViewHolder(@NonNull BookmarkViewHolder holder, int position) {
        Word currentWord = bookmarks.get(position);
        holder.wordText.setText(currentWord.getWord());

        // Set click listeners for search and delete buttons
        holder.searchButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSearchClick(currentWord);
            }
        });

        // Set click listener for delete button
        holder.deleteButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDeleteClick(currentWord);
            }
        });
    }

    // Returns the number of items in the list
    @Override
    public int getItemCount() {
        return bookmarks.size();
    }

    // Updates the list of bookmarks
    public void setBookmarks(List<Word> words) {
        this.bookmarks = words;
        notifyDataSetChanged();
    }

    // updates the view holder with the new data from the database
    // along with the search and delete buttons
    static class BookmarkViewHolder extends RecyclerView.ViewHolder {
        private TextView wordText;
        private ImageButton searchButton;
        private ImageButton deleteButton;

        public BookmarkViewHolder(@NonNull View itemView) {
            super(itemView);
            wordText = itemView.findViewById(R.id.bookmarkedWord4);
            searchButton = itemView.findViewById(R.id.bookmarkedSearch);
            deleteButton = itemView.findViewById(R.id.bookmarkedDelete);
        }
    }
}
