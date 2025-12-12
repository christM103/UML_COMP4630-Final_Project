package com.mobileapp.defineit;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.mobileapp.defineit.databinding.FragmentSettingsBinding;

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
        });

        // Font Size Radio Group
        binding.fontSizeGroup.setOnCheckedChangeListener((group, checkedId) -> {

        });


        binding.fontStyleGroup.setOnCheckedChangeListener((group, checkedId) -> {

        });



        return binding.getRoot();
    }

    private void checkFontSizeRadio(String size) {
        if (size.equals("small")) {
            binding.fontSizeGroup.check(binding.fontSmall.getId());
        } else if (size.equals("medium")) {
            binding.fontSizeGroup.check(binding.fontMedium.getId());
        } else if (size.equals("large")) {
            binding.fontSizeGroup.check(binding.fontLarge.getId());
        }
    }

    private void checkFontStyleRadio(String style) {
        if (style.equals("sans")) {
            binding.fontStyleGroup.check(binding.fontSans.getId());
        } else if (style.equals("serif")) {
            binding.fontStyleGroup.check(binding.fontSerif.getId());
        }
    }

//    private

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}