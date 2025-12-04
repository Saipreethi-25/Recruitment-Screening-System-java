package project;

import java.util.*;

public class RecruitmentSystem {
    private static Scanner sc = new Scanner(System.in);
    private static List<Candidate> candidates = new ArrayList<>();
    private static int nextId = 1001;

    public static void main(String[] args) {
        seedDemoData();

        JobPosition job = new JobPosition("Software Developer", "B.Tech", 2);
        Interviewer interviewer = new Interviewer("John Smith", "IT Department");

        System.out.println("\n========== RECRUITMENT SCREENING SYSTEM ==========");
        System.out.println(job + "\n");

        System.out.println("All Candidates:");
        Screening.displayCandidates(candidates);

        System.out.println("\nShortlisted Candidates:");
        List<Candidate> shortlisted = Screening.filterCandidates(candidates, job);
        Screening.displayCandidates(shortlisted);

        System.out.println("\nConducting Interviews...");
        for (Candidate c : shortlisted) {
            interviewer.conductInterview(c);
        }

        System.out.println("\nFinal Selected Candidates (Score > 60):");
        for (Candidate c : shortlisted) {
            if (c.getScore() > 60) {
                System.out.println(c);
            }
        }
    }

    private static void seedDemoData() {
        candidates.add(new Candidate(nextId++, "Alice", "B.Tech", 3));
        candidates.add(new Candidate(nextId++, "Bob", "MCA", 1.5));
        candidates.add(new Candidate(nextId++, "Charlie", "B.Tech", 4));
        candidates.add(new Candidate(nextId++, "David", "B.Sc", 2));
        candidates.add(new Candidate(nextId++, "Eve", "B.Tech", 1));
    }
}
