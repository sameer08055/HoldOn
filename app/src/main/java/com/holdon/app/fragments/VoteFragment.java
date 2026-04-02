package com.holdon.app.fragments;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.holdon.app.R;
import com.holdon.app.models.Dilemma;
import com.holdon.app.utils.DonutChartView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class VoteFragment extends Fragment {

    private LinearLayout votingArea;
    private LinearLayout resultsArea;
    private LinearLayout dilemmaCard;
    private LinearLayout tagsContainer;
    private LinearLayout btnVoteStay;
    private LinearLayout btnVoteWait;
    private LinearLayout btnVoteLetGo;

    private TextView txtDilemma;
    private TextView txtAuthor;
    private TextView txtPostedAgo;
    private TextView txtVoteCount;
    private TextView txtTimeLeft;
    private TextView txtYouChose;
    private TextView txtTotalVoted;
    private TextView txtLegendStay;
    private TextView txtLegendWait;
    private TextView txtLegendLetGo;
    private TextView btnSkip;
    private TextView btnSave;
    private TextView btnReport;
    private TextView btnNextDilemma;

    private DonutChartView donutChart;

    private List<Dilemma> dilemmas;
    private int currentIndex = 0;
    private boolean hasVoted = false;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_vote, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Bind views
        votingArea = view.findViewById(R.id.voting_area);
        resultsArea = view.findViewById(R.id.results_area);
        dilemmaCard = view.findViewById(R.id.dilemma_card);
        tagsContainer = view.findViewById(R.id.tags_container);

        btnVoteStay = view.findViewById(R.id.btn_vote_stay);
        btnVoteWait = view.findViewById(R.id.btn_vote_wait);
        btnVoteLetGo = view.findViewById(R.id.btn_vote_letgo);

        txtDilemma = view.findViewById(R.id.txt_dilemma);
        txtAuthor = view.findViewById(R.id.txt_author);
        txtPostedAgo = view.findViewById(R.id.txt_posted_ago);
        txtVoteCount = view.findViewById(R.id.txt_vote_count);
        txtTimeLeft = view.findViewById(R.id.txt_time_left);
        txtYouChose = view.findViewById(R.id.txt_you_chose);
        txtTotalVoted = view.findViewById(R.id.txt_total_voted);
        txtLegendStay = view.findViewById(R.id.txt_legend_stay);
        txtLegendWait = view.findViewById(R.id.txt_legend_wait);
        txtLegendLetGo = view.findViewById(R.id.txt_legend_letgo);

        btnSkip = view.findViewById(R.id.btn_skip);
        btnSave = view.findViewById(R.id.btn_save);
        btnReport = view.findViewById(R.id.btn_report);
        btnNextDilemma = view.findViewById(R.id.btn_next_dilemma);

        donutChart = view.findViewById(R.id.donut_chart);

        // Load sample data
        loadSampleDilemmas();

        // Set up click listeners
        setupClickListeners();

        // Show first dilemma
        showDilemma(currentIndex);
    }

    private void loadSampleDilemmas() {
        dilemmas = new ArrayList<>();

        dilemmas.add(new Dilemma(
                "1", "user_anon_1", true,
                "My parents want me to take over the family business. I want to be a musician. I feel torn between duty and passion.",
                Arrays.asList("family", "passion", "duty"),
                56, "13h", "6 hours ago",
                31, 22, 47
        ));

        dilemmas.add(new Dilemma(
                "2", "user_anon_2", true,
                "I got a job offer in another city but my partner doesn't want to move. Do I choose my career or my relationship?",
                Arrays.asList("career", "love", "moving"),
                128, "8h", "2 hours ago",
                18, 35, 47
        ));

        dilemmas.add(new Dilemma(
                "3", "user_anon_3", true,
                "My best friend told me a secret about someone I care about. Do I keep the secret or tell the truth?",
                Arrays.asList("friendship", "honesty", "trust"),
                89, "22h", "12 hours ago",
                42, 28, 30
        ));

        dilemmas.add(new Dilemma(
                "4", "user_anon_4", true,
                "I've been at my job for 5 years. It's stable but I'm miserable. Should I quit without a backup plan?",
                Arrays.asList("career", "risk", "happiness"),
                203, "6h", "1 hour ago",
                25, 40, 35
        ));

        dilemmas.add(new Dilemma(
                "5", "user_anon_5", true,
                "My family wants me to attend every holiday gathering but it's draining my mental health. Should I set boundaries?",
                Arrays.asList("family", "mental health", "boundaries"),
                74, "18h", "4 hours ago",
                20, 15, 65
        ));
    }

    private void setupClickListeners() {
        btnVoteStay.setOnClickListener(v -> onVote("Stay"));
        btnVoteWait.setOnClickListener(v -> onVote("Wait"));
        btnVoteLetGo.setOnClickListener(v -> onVote("Let Go"));

        btnSkip.setOnClickListener(v -> skipDilemma());
        btnSave.setOnClickListener(v -> saveDilemma());
        btnReport.setOnClickListener(v -> reportDilemma());
        btnNextDilemma.setOnClickListener(v -> nextDilemma());
    }

    private void showDilemma(int index) {
        if (index >= dilemmas.size()) {
            index = 0; // Loop back
        }
        currentIndex = index;
        hasVoted = false;

        Dilemma dilemma = dilemmas.get(currentIndex);

        // Reset visibility
        votingArea.setVisibility(View.VISIBLE);
        votingArea.setAlpha(1f);
        resultsArea.setVisibility(View.GONE);

        // Populate card
        txtAuthor.setText(dilemma.getAuthorName());
        txtPostedAgo.setText(dilemma.getPostedAgo());
        txtDilemma.setText(dilemma.getText());
        txtVoteCount.setText(String.format("✦ %d votes", dilemma.getTotalVotes()));
        txtTimeLeft.setText(String.format("◷ %s left", dilemma.getTimeLeft()));

        // Populate tags
        tagsContainer.removeAllViews();
        for (String tag : dilemma.getTags()) {
            TextView tagView = new TextView(getContext());
            tagView.setText("☆ " + tag);
            tagView.setTextSize(12);
            tagView.setTextColor(getResources().getColor(R.color.tag_text, null));
            tagView.setBackground(getResources().getDrawable(R.drawable.bg_tag, null));

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMarginEnd(8);
            tagView.setLayoutParams(params);

            tagsContainer.addView(tagView);
        }

        // Entrance animation for dilemma card
        dilemmaCard.setTranslationX(300f);
        dilemmaCard.setAlpha(0f);
        dilemmaCard.animate()
                .translationX(0f)
                .alpha(1f)
                .setDuration(400)
                .setInterpolator(new AccelerateDecelerateInterpolator())
                .start();

        // Animate vote buttons in with stagger
        animateVoteButtonsIn();
    }

    private void animateVoteButtonsIn() {
        LinearLayout[] buttons = {btnVoteStay, btnVoteWait, btnVoteLetGo};
        for (int i = 0; i < buttons.length; i++) {
            buttons[i].setScaleX(0f);
            buttons[i].setScaleY(0f);
            buttons[i].setAlpha(0f);
            buttons[i].animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .alpha(1f)
                    .setDuration(400)
                    .setStartDelay(200 + (i * 100L))
                    .setInterpolator(new OvershootInterpolator(1.2f))
                    .start();
        }
    }

    private void onVote(String choice) {
        if (hasVoted) return;
        hasVoted = true;

        Dilemma dilemma = dilemmas.get(currentIndex);

        // Determine which button was tapped for pulse animation
        View chosenButton;
        switch (choice) {
            case "Stay":
                chosenButton = btnVoteStay;
                break;
            case "Wait":
                chosenButton = btnVoteWait;
                break;
            default:
                chosenButton = btnVoteLetGo;
                break;
        }

        // Pulse animation on chosen button
        ObjectAnimator scaleUpX = ObjectAnimator.ofFloat(chosenButton, "scaleX", 1f, 1.15f);
        ObjectAnimator scaleUpY = ObjectAnimator.ofFloat(chosenButton, "scaleY", 1f, 1.15f);
        ObjectAnimator scaleDownX = ObjectAnimator.ofFloat(chosenButton, "scaleX", 1.15f, 1f);
        ObjectAnimator scaleDownY = ObjectAnimator.ofFloat(chosenButton, "scaleY", 1.15f, 1f);

        scaleUpX.setDuration(150);
        scaleUpY.setDuration(150);
        scaleDownX.setDuration(150);
        scaleDownY.setDuration(150);

        AnimatorSet pulseUp = new AnimatorSet();
        pulseUp.playTogether(scaleUpX, scaleUpY);

        AnimatorSet pulseDown = new AnimatorSet();
        pulseDown.playTogether(scaleDownX, scaleDownY);

        AnimatorSet pulse = new AnimatorSet();
        pulse.playSequentially(pulseUp, pulseDown);
        pulse.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                // Fade out voting area
                votingArea.animate()
                        .alpha(0f)
                        .setDuration(300)
                        .withEndAction(() -> {
                            votingArea.setVisibility(View.GONE);
                            showResults(choice, dilemma);
                        })
                        .start();
            }
        });
        pulse.start();
    }

    private void showResults(String choice, Dilemma dilemma) {
        int chosenPercent;
        switch (choice) {
            case "Stay":
                chosenPercent = dilemma.getStayPercent();
                break;
            case "Wait":
                chosenPercent = dilemma.getWaitPercent();
                break;
            default:
                chosenPercent = dilemma.getLetGoPercent();
                break;
        }

        // Update donut chart
        donutChart.setData(
                dilemma.getStayPercent(),
                dilemma.getWaitPercent(),
                dilemma.getLetGoPercent(),
                choice,
                chosenPercent
        );

        // Update legend
        txtLegendStay.setText("Stay " + dilemma.getStayPercent() + "%");
        txtLegendWait.setText("Wait " + dilemma.getWaitPercent() + "%");
        txtLegendLetGo.setText("Let Go " + dilemma.getLetGoPercent() + "%");

        // Update "you and X% chose Y"
        txtYouChose.setText(String.format("you and %d%% chose %s", chosenPercent, choice));
        txtTotalVoted.setText(String.format("%d people voted on this dilemma", dilemma.getTotalVotes()));

        // Shrink the dilemma card text
        txtDilemma.setMaxLines(2);

        // Show results with slide-up animation
        resultsArea.setVisibility(View.VISIBLE);
        resultsArea.setTranslationY(200f);
        resultsArea.setAlpha(0f);
        resultsArea.animate()
                .translationY(0f)
                .alpha(1f)
                .setDuration(500)
                .setInterpolator(new AccelerateDecelerateInterpolator())
                .start();
    }

    private void skipDilemma() {
        // Slide out current dilemma
        dilemmaCard.animate()
                .translationX(-500f)
                .alpha(0f)
                .setDuration(300)
                .withEndAction(() -> {
                    showDilemma(currentIndex + 1);
                })
                .start();
    }

    private void saveDilemma() {
        if (getContext() != null) {
            Toast.makeText(getContext(), "Saved", Toast.LENGTH_SHORT).show();
        }
    }

    private void reportDilemma() {
        if (getContext() != null) {
            // In a real app, show a confirmation dialog
            Toast.makeText(getContext(), "Reported. Thank you.", Toast.LENGTH_SHORT).show();
        }
    }

    private void nextDilemma() {
        // Slide out results and current card
        View rootView = getView();
        if (rootView == null) return;

        rootView.animate()
                .translationX(-rootView.getWidth())
                .alpha(0f)
                .setDuration(300)
                .withEndAction(() -> {
                    rootView.setTranslationX(0f);
                    rootView.setAlpha(1f);
                    txtDilemma.setMaxLines(Integer.MAX_VALUE);
                    showDilemma(currentIndex + 1);
                })
                .start();
    }
}
