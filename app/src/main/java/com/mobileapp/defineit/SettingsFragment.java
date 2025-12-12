package com.mobileapp.defineit;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.mobileapp.defineit.databinding.FragmentSettingsBinding;

// Settings Fragment
public class SettingsFragment extends Fragment {
    private FragmentSettingsBinding binding;
    private SharedPreferences sharedPreferences;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentSettingsBinding.inflate(inflater, container, false);

        // Initialize the SharedPreferences
        sharedPreferences = requireActivity().getSharedPreferences("defineit_settings", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        // Load the saved settings
        boolean isDarkMode = sharedPreferences.getBoolean("dark_mode", false);
        String size = sharedPreferences.getString("font_size", "medium");
        String style = sharedPreferences.getString("font_style", "sans");

        // UI matches saved settings
        binding.darkModeSwitch.setChecked(isDarkMode);
        checkFontSizeRadio(size);
        checkFontStyleRadio(style);

        // Dark Mode Switch
        binding.darkModeSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            editor.putBoolean("dark_mode", isChecked);
            editor.apply();
            // TODO Apply the new theme

        });

        // Font Size Radio Group
        binding.fontSizeGroup.setOnCheckedChangeListener((group, checkedId) -> {
            // TODO Save the selected font size to SharedPreferences
        });

        binding.fontStyleGroup.setOnCheckedChangeListener((group, checkedId) -> {
            // TODO Save the selected font style to SharedPreferences
        });

        return binding.getRoot();
    }

    // checks the font size radio button
    private void checkFontSizeRadio(String size) {
        switch (size) {
            case "small":
                binding.fontSizeGroup.check(binding.fontSmall.getId());
                break;
            case "medium":
                binding.fontSizeGroup.check(binding.fontMedium.getId());
                break;
            case "large":
                binding.fontSizeGroup.check(binding.fontLarge.getId());
                break;
        }
    }

    // checks the font style radio button
    private void checkFontStyleRadio(String style) {
        if (style.equals("sans")) {
            binding.fontStyleGroup.check(binding.fontSans.getId());
        } else if (style.equals("serif")) {
            binding.fontStyleGroup.check(binding.fontSerif.getId());
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}