package project;

import java.util.*;

public class Screening {
    public static List<Candidate> filterCandidates(List<Candidate> candidates, JobPosition job) {
        List<Candidate> shortlisted = new ArrayList<>();

        for (Candidate c : candidates) {
            if (c.getQualification().equalsIgnoreCase(job.getQualification())
                    && c.getExperience() >= job.getMinExperience()) {
                shortlisted.add(c);
            }
        }

        return shortlisted;
    }

    public static void displayCandidates(List<Candidate> list) {
        if (list.isEmpty()) {
            System.out.println("No candidates found!");
        } else {
            for (Candidate c : list) {
                System.out.println(c);
            }
        }
    }
}
