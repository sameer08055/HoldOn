package com.holdon.app.utils;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.holdon.app.models.Dilemma;

import java.util.ArrayList;
import java.util.List;

public class FirebaseManager {

    private static FirebaseManager instance;
    private final FirebaseAuth auth;
    private final DatabaseReference db;

    // Callbacks
    public interface AuthCallback {
        void onSuccess(String uid);
        void onFailure(String error);
    }

    public interface DilemmasCallback {
        void onLoaded(List<Dilemma> dilemmas);
        void onFailure(String error);
    }

    public interface VoteCallback {
        void onSuccess();
        void onFailure(String error);
    }

    // Singleton
    private FirebaseManager() {
        auth = FirebaseAuth.getInstance();
        db = FirebaseDatabase.getInstance().getReference();
    }

    public static FirebaseManager getInstance() {
        if (instance == null) {
            instance = new FirebaseManager();
        }
        return instance;
    }

    // --- AUTH ---

    public void signInAnonymously(AuthCallback callback) {
        // If already signed in, return existing UID
        FirebaseUser current = auth.getCurrentUser();
        if (current != null) {
            callback.onSuccess(current.getUid());
            return;
        }

        auth.signInAnonymously()
                .addOnSuccessListener(result -> {
                    String uid = result.getUser().getUid();
                    callback.onSuccess(uid);
                })
                .addOnFailureListener(e -> callback.onFailure(e.getMessage()));
    }

    public String getCurrentUid() {
        FirebaseUser user = auth.getCurrentUser();
        return user != null ? user.getUid() : null;
    }

    // --- DILEMMAS ---

    public void loadDilemmas(DilemmasCallback callback) {
        db.child("dilemmas")
                .orderByChild("timestamp")
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot snapshot) {
                        List<Dilemma> dilemmas = new ArrayList<>();
                        for (DataSnapshot child : snapshot.getChildren()) {
                            Dilemma d = child.getValue(Dilemma.class);
                            if (d != null) {
                                d.setId(child.getKey());
                                dilemmas.add(0, d); // newest first
                            }
                        }
                        callback.onLoaded(dilemmas);
                    }

                    @Override
                    public void onCancelled(DatabaseError error) {
                        callback.onFailure(error.getMessage());
                    }
                });
    }

    public void postDilemma(Dilemma dilemma, VoteCallback callback) {
        String key = db.child("dilemmas").push().getKey();
        if (key == null) {
            callback.onFailure("Could not generate key");
            return;
        }
        dilemma.setId(key);
        db.child("dilemmas").child(key).setValue(dilemma)
                .addOnSuccessListener(unused -> callback.onSuccess())
                .addOnFailureListener(e -> callback.onFailure(e.getMessage()));
    }

    // --- VOTING ---

    public void submitVote(String dilemmaId, String choice, VoteCallback callback) {
        String uid = getCurrentUid();
        if (uid == null) {
            callback.onFailure("Not signed in");
            return;
        }

        // Check if user already voted
        db.child("votes").child(dilemmaId).child(uid)
                .get()
                .addOnSuccessListener(snapshot -> {
                    if (snapshot.exists()) {
                        callback.onFailure("Already voted");
                        return;
                    }
                    // Record the vote
                    db.child("votes").child(dilemmaId).child(uid).setValue(choice);

                    // Increment the correct counter
                    String field;
                    switch (choice) {
                        case "Stay": field = "stayVotes"; break;
                        case "Wait": field = "waitVotes"; break;
                        default:     field = "letGoVotes"; break;
                    }

                    DatabaseReference voteRef = db.child("dilemmas")
                            .child(dilemmaId).child(field);

                    voteRef.get().addOnSuccessListener(snap -> {
                        long current = snap.exists() ? (long) snap.getValue() : 0;
                        voteRef.setValue(current + 1)
                                .addOnSuccessListener(u -> callback.onSuccess())
                                .addOnFailureListener(e -> callback.onFailure(e.getMessage()));
                    });
                })
                .addOnFailureListener(e -> callback.onFailure(e.getMessage()));
    }
}