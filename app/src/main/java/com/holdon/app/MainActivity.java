package com.holdon.app;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.holdon.app.fragments.PlaceholderFragment;
import com.holdon.app.fragments.VoteFragment;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigation = findViewById(R.id.bottom_navigation);

        // Set Vote as default selected tab
        bottomNavigation.setSelectedItemId(R.id.nav_vote);

        // Load the Vote fragment by default
        if (savedInstanceState == null) {
            loadFragment(new VoteFragment());
        }

        bottomNavigation.setOnItemSelectedListener(item -> {
            Fragment fragment;
            int itemId = item.getItemId();

            if (itemId == R.id.nav_feed) {
                fragment = PlaceholderFragment.newInstance("Feed");
            } else if (itemId == R.id.nav_explore) {
                fragment = PlaceholderFragment.newInstance("Explore");
            } else if (itemId == R.id.nav_post) {
                fragment = PlaceholderFragment.newInstance("Post");
            } else if (itemId == R.id.nav_vote) {
                fragment = new VoteFragment();
            } else if (itemId == R.id.nav_profile) {
                fragment = PlaceholderFragment.newInstance("You");
            } else {
                return false;
            }

            loadFragment(fragment);
            return true;
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}
