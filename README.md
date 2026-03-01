# CVision

Resume Screening System
A Java-based system that automatically evaluates resumes based on skills, experience, and education, and shortlists candidates.
Project Structure


> model      - Resume & JobRequirement classes
> rules      - Screening rules (Skill, Experience, Education, FinalDecision)
> service    - ResumeScreeningService applies rules
> util       - Input parsing utilities
> controller - Main entry point (ResumeController)


**Features**
> Encapsulation & OOP principles
> Interface-based, rule-driven design
> Layered architecture with clear separation
> Extendable: add new rules without changing core logic


**How It Works**
> User inputs candidate details.
> Job requirements are defined.
> Service applies rules: skills, experience, education, final decision.
> Outputs score and shortlisting status.

**Sample Output**

Candidate: Pushker
Score: 55.0
Shortlisted: true


**How to Run**
> Clone repo.
> Open in IntelliJ.
> Run ResumeController.java and input candidate details.
