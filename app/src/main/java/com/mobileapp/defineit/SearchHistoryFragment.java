package com.mobileapp.defineit;

import static com.mobileapp.defineit.SearchHistoryManager.gethistory;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import com.mobileapp.defineit.databinding.FragmentSearchHistBinding;

import java.util.List;


public class SearchHistoryFragment extends Fragment {
    FragmentSearchHistBinding binding;
    private ArrayAdapter<String> adapter;
    private List<String> history;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentSearchHistBinding.inflate(inflater, container, false);
        View view = binding.getRoot();

        // load history
        history = SearchHistoryManager.gethistory(requireContext());
        // creat adpater
         adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_list_item_1,
                history
        );
        binding.historyListView.setAdapter(adapter);

        binding.historyListView.setOnItemClickListener((parent,v,position,id)->{
            String slectedword = history.get(position);
            Toast.makeText(requireContext(),"Selected " + slectedword, Toast.LENGTH_SHORT).show();
        });

        binding.clearHistoryButton.setOnClickListener(v ->{
            SearchHistoryManager.clear_history(requireContext());
            refreshHistory();
        });

        //update empty state
        updateEmptyState();
        return view;

    }

    public void onResume(){
        super.onResume();
        // refresh history when return to the secreen
        refreshHistory();
    }
    private void refreshHistory(){
        history.clear();
        history.addAll(gethistory(requireContext()));
        adapter.notifyDataSetChanged();
        updateEmptyState();
    }

    private void updateEmptyState(){
        if(history.isEmpty()){
            binding.emptyHistoryText.setVisibility(View.VISIBLE);
            binding.historyListView.setVisibility(View.GONE);
        } else {
            binding.emptyHistoryText.setVisibility(View.GONE);
            binding.historyListView.setVisibility(View.VISIBLE);

        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}