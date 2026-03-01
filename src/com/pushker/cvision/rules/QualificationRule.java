package com.pushker.cvision.rules;

import com.pushker.cvision.model.JobRequirement;
import com.pushker.cvision.model.Resume;

public class QualificationRule implements ScreeningRule {

    @Override
    public void apply(Resume resume, JobRequirement job) {

        if (resume.getEducation().equalsIgnoreCase(job.getRequiredEducation())) {
            resume.addScore(15);
        }
    }
}