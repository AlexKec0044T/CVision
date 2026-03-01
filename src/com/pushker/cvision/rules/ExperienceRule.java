package com.pushker.cvision.rules;

import com.pushker.cvision.model.JobRequirement;
import com.pushker.cvision.model.Resume;

public class ExperienceRule implements ScreeningRule {

    @Override
    public void apply(Resume resume, JobRequirement job) {

        if (resume.getYearsOfExperience() >= job.getMinExperience()) {
            resume.addScore(20);
        } else {
            resume.addScore(-10);
        }
    }
}
