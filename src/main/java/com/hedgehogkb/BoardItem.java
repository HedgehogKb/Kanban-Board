package com.hedgehogkb;

import java.util.Date;

public class BoardItem {
    private String title;
    private String text;
    private int importance;
    private Date dueDate; // look into calendar and dateformat class
    private double timeRequirement; // the amount of time it should take to complete. Will  be in hours.

    public BoardItem() {
        this.title = "title";
        this.text = "Example text.";
        this.importance = 1;

        this.dueDate = null;
        this.timeRequirement = -1;
    }

    public BoardItem(String title, String text) {
        this();
        this.title = title;
        this.text = text;
    }

    public BoardItem(String title, String text, int importance) {
        this(title, text);
        this.importance = importance;
    }

    public BoardItem(String title, String text, int importance, Date dueDate, double timeRequirement) {
        this.title = title;
        this.text = text;
        this.importance = importance;
        this.dueDate = dueDate;
        this.timeRequirement = timeRequirement;
    }

    public double getImmediacyValue() {
        return importance;
    }

    public String getTitle() {
        return this.title;
    }
}
