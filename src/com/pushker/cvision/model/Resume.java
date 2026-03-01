package com.pushker.cvision.model;

import java.util.List;

public class Resume {

    private String name;
    private int yearsOfExperience;
    private List<String> skills;
    private String education;
    private double score;
    private boolean shortlisted;

    public Resume(String name, int yearsOfExperience, List<String> skills, String education) {
        this.name = name;
        this.yearsOfExperience = yearsOfExperience;
        this.skills = skills;
        this.education = education;
        this.score = 0.0;
        this.shortlisted = false;
    }

    public String getName() { return name; }
    public int getYearsOfExperience() { return yearsOfExperience; }
    public List<String> getSkills() { return skills; }
    public String getEducation() { return education; }
    public double getScore() { return score; }
    public boolean isShortlisted() { return shortlisted; }

    public void addScore(double points) {
        this.score += points;
    }

    public void setShortlisted(boolean shortlisted) {
        this.shortlisted = shortlisted;
    }
}