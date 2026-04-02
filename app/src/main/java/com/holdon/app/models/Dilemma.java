package com.holdon.app.models;

import java.util.List;

public class Dilemma {
    private String id;
    private String authorName;
    private boolean isAnonymous;
    private String text;
    private List<String> tags;
    private int totalVotes;
    private String timeLeft;
    private String postedAgo;
    private int stayPercent;
    private int waitPercent;
    private int letGoPercent;

    public Dilemma(String id, String authorName, boolean isAnonymous, String text,
                   List<String> tags, int totalVotes, String timeLeft, String postedAgo,
                   int stayPercent, int waitPercent, int letGoPercent) {
        this.id = id;
        this.authorName = authorName;
        this.isAnonymous = isAnonymous;
        this.text = text;
        this.tags = tags;
        this.totalVotes = totalVotes;
        this.timeLeft = timeLeft;
        this.postedAgo = postedAgo;
        this.stayPercent = stayPercent;
        this.waitPercent = waitPercent;
        this.letGoPercent = letGoPercent;
    }

    // Getters
    public String getId() { return id; }
    public String getAuthorName() { return isAnonymous ? "anonymous" : authorName; }
    public boolean isAnonymous() { return isAnonymous; }
    public String getText() { return text; }
    public List<String> getTags() { return tags; }
    public int getTotalVotes() { return totalVotes; }
    public String getTimeLeft() { return timeLeft; }
    public String getPostedAgo() { return postedAgo; }
    public int getStayPercent() { return stayPercent; }
    public int getWaitPercent() { return waitPercent; }
    public int getLetGoPercent() { return letGoPercent; }

    // Setters
    public void setTotalVotes(int totalVotes) { this.totalVotes = totalVotes; }
}
