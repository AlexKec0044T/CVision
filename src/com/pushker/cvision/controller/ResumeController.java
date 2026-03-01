
package com.pushker.cvision.controller;

import com.pushker.cvision.model.JobRequirement;
import com.pushker.cvision.model.Resume;
import com.pushker.cvision.services.ResumeScreening;
import com.pushker.cvision.input.InputResume;

import java.util.List;
import java.util.Scanner;

public class ResumeController {

    public void start() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Candidate Name:");
        String name = scanner.nextLine();

        System.out.println("Enter Years of Experience:");
        int experience = Integer.parseInt(scanner.nextLine());

        System.out.println("Enter Skills (comma separated):");
        List<String> skills = InputResume.parseSkills(scanner.nextLine());

        System.out.println("Enter Education:");
        String education = scanner.nextLine();

        Resume resume = new Resume(name, experience, skills, education);

        List<String> requiredSkills = List.of("Java", "OOP", "SQL");
        JobRequirement job = new JobRequirement(requiredSkills, 2, "B.Tech", 50);

        ResumeScreening service = new ResumeScreening();
        service.evaluate(resume, job);

        System.out.println("\n---- Screening Result ----");
        System.out.println("Candidate: " + resume.getName());
        System.out.println("Score: " + resume.getScore());
        System.out.println("Shortlisted: " + resume.isShortlisted());

        scanner.close();
    }
}