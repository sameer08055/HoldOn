package com.holdon.app.models;

import java.util.List;

public class Dilemma {
    private String id;
    private String authorId;       // Firebase UID of poster
    private String authorName;
    private boolean anonymous;
    private String text;
    private List<String> tags;
    private long timestamp;        // System.currentTimeMillis()
    private int stayVotes;         // raw counts, not percentages
    private int waitVotes;
    private int letGoVotes;

    // Required no-arg constructor for Firebase
    public Dilemma() {}

    public Dilemma(String authorId, String authorName, boolean anonymous,
                   String text, List<String> tags) {
        this.authorId = authorId;
        this.authorName = authorName;
        this.anonymous = anonymous;
        this.text = text;
        this.tags = tags;
        this.timestamp = System.currentTimeMillis();
        this.stayVotes = 0;
        this.waitVotes = 0;
        this.letGoVotes = 0;
    }

    // --- Getters ---
    public String getId() { return id; }
    public String getAuthorId() { return authorId; }
    public String getAuthorName() { return anonymous ? "anonymous" : authorName; }
    public boolean isAnonymous() { return anonymous; }
    public String getText() { return text; }
    public List<String> getTags() { return tags; }
    public long getTimestamp() { return timestamp; }
    public int getStayVotes() { return stayVotes; }
    public int getWaitVotes() { return waitVotes; }
    public int getLetGoVotes() { return letGoVotes; }

    // --- Setters (required by Firebase) ---
    public void setId(String id) { this.id = id; }
    public void setAuthorId(String authorId) { this.authorId = authorId; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }
    public void setAnonymous(boolean anonymous) { this.anonymous = anonymous; }
    public void setText(String text) { this.text = text; }
    public void setTags(List<String> tags) { this.tags = tags; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
    public void setStayVotes(int stayVotes) { this.stayVotes = stayVotes; }
    public void setWaitVotes(int waitVotes) { this.waitVotes = waitVotes; }
    public void setLetGoVotes(int letGoVotes) { this.letGoVotes = letGoVotes; }

    // --- Computed helpers (not stored in Firebase) ---
    public int getTotalVotes() {
        return stayVotes + waitVotes + letGoVotes;
    }

    public int getStayPercent() {
        int total = getTotalVotes();
        return total == 0 ? 0 : Math.round((stayVotes * 100f) / total);
    }

    public int getWaitPercent() {
        int total = getTotalVotes();
        return total == 0 ? 0 : Math.round((waitVotes * 100f) / total);
    }

    public int getLetGoPercent() {
        int total = getTotalVotes();
        return total == 0 ? 0 : Math.round((letGoVotes * 100f) / total);
    }
}