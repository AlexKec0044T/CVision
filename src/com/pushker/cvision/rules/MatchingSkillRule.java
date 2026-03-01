package com.pushker.cvision.rules;

import com.pushker.cvision.model.JobRequirement;
import com.pushker.cvision.model.Resume;

public class MatchingSkillRule implements ScreeningRule {

    @Override
    public void apply(Resume resume, JobRequirement job) {

        for (String requiredSkill : job.getRequiredSkills()) {
            if (resume.getSkills().contains(requiredSkill)) {
                resume.addScore(10);
            }
        }
    }
}