package project;

public class Interviewer {
    private String name;
    private String department;

    public Interviewer(String name, String department) {
        this.name = name;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public void conductInterview(Candidate c) {
        double score = (Math.random() * 50) + (c.getExperience() * 5); // Basic scoring logic
        c.setScore(score);
        System.out.println("Interview done by " + name + " (Dept: " + department + ")");
        System.out.println("Candidate " + c.getName() + " scored: " + String.format("%.2f", score));
    }
}
