package com.pushker.cvision.services;

import com.pushker.cvision.model.JobRequirement;
import com.pushker.cvision.model.Resume;
import com.pushker.cvision.rules.*;

import java.util.ArrayList;
import java.util.List;

public class ResumeScreening {

    private List<ScreeningRule> rules;

    public ResumeScreening() {
        rules = new ArrayList<>();
        rules.add(new MatchingSkillRule());
        rules.add(new ExperienceRule());
        rules.add(new QualificationRule());
        rules.add(new FinalSelectionRule());
    }

    public void evaluate(Resume resume, JobRequirement job) {
        for (ScreeningRule rule : rules) {
            rule.apply(resume, job);
        }
    }
}