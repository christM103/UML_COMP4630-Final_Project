/***********************************************
 Authors: Miguel Echeverry, Christian Milord, Marvens Luc, Alireza Jahanban
 Date: 12/25/2025
 Purpose: The purpose of the program is to assist students (or just anyone looking to learn new words)
    in learning what a word means, how to pronounce the word, along with synonyms and antonyms to the word.
 What Learned:
    Miguel Echeverry - How to pull information from an API and display it in a UI along with TEAMWORK (for word lookup)
    Christian Milord - How to design sleek and user friendly UIs (UI)
    Alireza Jahanban - How to design a Database with Room, how to use it, and how to manage it asynchronously (for word bookmarking)
    Marvens Luc - File I/O on java and how to manage it asychronously (for word history)
 Sources of Help:
    - Slides from class
    - Room - https://developer.android.com/codelabs/android-room-with-a-view#0
    - RetroFit - https://square.github.io/retrofit/
 Time Spent (Hours): 50-ish hours (4 - 6 hours per week)
 ***********************************************/

/*
Mobile App Development I -- COMP.4630 Honor Statement
The practice of good ethical behavior is essential for maintaining good order
in the classroom, providing an enriching learning experience for students,
and training as a practicing computing professional upon graduation. This
practice is manifested in the University's Academic Integrity policy.
Students are expected to strictly avoid academic dishonesty and adhere to the
Academic Integrity policy as outlined in the course catalog. Violations will
be dealt with as outlined therein. All programming assignments in this class
are to be done by the student alone unless otherwise specified. No outside
help is permitted except the instructor and approved tutors.
I certify that the work submitted with this assignment is mine and was
generated in a manner consistent with this document, the course academic
policy on the course website on Blackboard, and the UMass Lowell academic
code.
Date: 12/25/2025
Names: Miguel Echeverry, Christian Milord, Marvens Luc, Alireza Jahanban
*/

package com.mobileapp.defineit;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.NavigationUI;

import com.google.android.material.navigation.NavigationView;
import com.mobileapp.defineit.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    ActivityMainBinding binding;
    private DrawerLayout drawerLayout;
    private ActionBarDrawerToggle toggle;
    private NavController navController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.navHostFragment, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Set up toolbar as ActionBar
        setSupportActionBar(binding.toolbar);

        // Set up navigation
        drawerLayout = binding.drawerLayout;

        // Find NavController - wait for fragment to be ready
        binding.navHostFragment.post(() -> {
            navController = Navigation.findNavController(this, R.id.nav_host_fragment);

            // Connect NavigationView with NavController
            NavigationUI.setupWithNavController(binding.navView, navController);

            // listener to close drawer when search icon is clicked
            binding.navView.setNavigationItemSelectedListener(item -> {
                boolean handled = NavigationUI.onNavDestinationSelected(item, navController);
                drawerLayout.closeDrawer(GravityCompat.START);
                return handled;
            });
        });

        // Set up ActionBarDrawerToggle for hamburger icon and swipe gesture
        toggle = new ActionBarDrawerToggle(
                this,
                drawerLayout,
                binding.toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close
        );
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
    }
}