package com.holdon.app;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.holdon.app.fragments.PlaceholderFragment;
import com.holdon.app.fragments.VoteFragment;
import com.holdon.app.utils.FirebaseManager;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";
    private BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Sign in anonymously first, then set up UI
        FirebaseManager.getInstance().signInAnonymously(new FirebaseManager.AuthCallback() {
            @Override
            public void onSuccess(String uid) {
                Log.d(TAG, "Signed in: " + uid);
                setupNavigation(savedInstanceState);
            }

            @Override
            public void onFailure(String error) {
                Log.e(TAG, "Auth failed: " + error);
                // Still set up UI even if auth fails
                setupNavigation(savedInstanceState);
            }
        });
    }

    private void setupNavigation(Bundle savedInstanceState) {
        bottomNavigation = findViewById(R.id.bottom_navigation);
        bottomNavigation.setSelectedItemId(R.id.nav_vote);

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