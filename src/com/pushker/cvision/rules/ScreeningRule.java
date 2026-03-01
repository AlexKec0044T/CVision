package com.pushker.cvision.rules;

import com.pushker.cvision.model.JobRequirement;
import com.pushker.cvision.model.Resume;

public interface ScreeningRule {
    void apply(Resume resume, JobRequirement job);
}
