package com.pushker.cvision.model;

import java.util.List;

public class JobRequirement {

    private List<String> requiredSkills;
    private int minExperience;
    private String requiredEducation;
    private int passingScore;

    public JobRequirement(List<String> requiredSkills, int minExperience,
                          String requiredEducation, int passingScore) {
        this.requiredSkills = requiredSkills;
        this.minExperience = minExperience;
        this.requiredEducation = requiredEducation;
        this.passingScore = passingScore;
    }

    public List<String> getRequiredSkills() { return requiredSkills; }
    public int getMinExperience() { return minExperience; }
    public String getRequiredEducation() { return requiredEducation; }
    public int getPassingScore() { return passingScore; }
}