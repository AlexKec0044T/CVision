package com.pushker.cvision.rules;

import com.pushker.cvision.model.JobRequirement;
import com.pushker.cvision.model.Resume;

public class FinalSelectionRule implements ScreeningRule {

    @Override
    public void apply(Resume resume, JobRequirement job) {

        if (resume.getScore() >= job.getPassingScore()) {
            resume.setShortlisted(true);
        } else {
            resume.setShortlisted(false);
        }
    }
}