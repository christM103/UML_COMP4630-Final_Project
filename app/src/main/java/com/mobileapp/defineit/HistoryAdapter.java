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

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder> {

    private List<String> history = new ArrayList<>();
    private final OnHistoryClickListener listener;

    // Interface for handling history click events
    public interface OnHistoryClickListener {
        void onSearchClick(String word);
        void onDeleteClick(String word);
    }

    public HistoryAdapter(OnHistoryClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public HistoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.history_item, parent, false);
        return new HistoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HistoryViewHolder holder, int position) {
        // FIX 5: Get the word as a String
        final String currentWord = history.get(position);

        holder.wordText.setText(currentWord);

        // Set click listeners for search and delete buttons
        holder.searchButton.setOnClickListener(v -> {
            if (listener != null) {
                // Pass the String word
                listener.onSearchClick(currentWord);
            }
        });

        // Set click listener for delete button
        holder.deleteButton.setOnClickListener(v -> {
            if (listener != null) {
                // Pass the String word
                listener.onDeleteClick(currentWord);
            }
        });
    }

    // returns the size of history
    @Override
    public int getItemCount() {
        return history.size();
    }

    // Updates the list of history
    public void setHistory(List<String> words) {
        this.history = words;
        notifyDataSetChanged();
    }

    // updates the view holder with the new data from the database
    // along with the search and delete buttons
    static class HistoryViewHolder extends RecyclerView.ViewHolder {
        private final TextView wordText;
        private final ImageButton searchButton;
        private final ImageButton deleteButton;

        public HistoryViewHolder(@NonNull View itemView) {
            super(itemView);
            wordText = itemView.findViewById(R.id.historyWordText);
            searchButton = itemView.findViewById(R.id.historySearchButton);
            deleteButton = itemView.findViewById(R.id.historyDeleteButton);
        }
    }
}