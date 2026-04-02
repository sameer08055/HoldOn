package com.holdon.app.fragments;

import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.holdon.app.R;

/**
 * Placeholder fragment for screens that are not yet implemented.
 * Used for Feed, Explore, Post, and Profile tabs.
 */
public class PlaceholderFragment extends Fragment {

    private static final String ARG_TITLE = "title";

    public static PlaceholderFragment newInstance(String title) {
        PlaceholderFragment fragment = new PlaceholderFragment();
        Bundle args = new Bundle();
        args.putString(ARG_TITLE, title);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        LinearLayout layout = new LinearLayout(getContext());
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setLayoutParams(new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT));
        layout.setBackgroundColor(getResources().getColor(R.color.background_warm, null));

        String title = getArguments() != null ? getArguments().getString(ARG_TITLE, "Screen") : "Screen";

        TextView titleView = new TextView(getContext());
        titleView.setText(title);
        titleView.setTextSize(24);
        titleView.setTextColor(getResources().getColor(R.color.header_text, null));
        titleView.setGravity(Gravity.CENTER);
        layout.addView(titleView);

        TextView subtitleView = new TextView(getContext());
        subtitleView.setText("Coming soon");
        subtitleView.setTextSize(14);
        subtitleView.setTextColor(getResources().getColor(R.color.text_tertiary, null));
        subtitleView.setGravity(Gravity.CENTER);
        subtitleView.setPadding(0, 8, 0, 0);
        layout.addView(subtitleView);

        return layout;
    }
}
