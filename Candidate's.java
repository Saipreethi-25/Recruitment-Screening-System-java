package project;

public class Candidate {
    private int id;
    private String name;
    private String qualification;
    private double experience;
    private double score;

    public Candidate(int id, String name, String qualification, double experience) {
        this.id = id;
        this.name = name;
        this.qualification = qualification;
        this.experience = experience;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getQualification() {
        return qualification;
    }

    public double getExperience() {
        return experience;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Qualification: %s | Exp: %.1f yrs | Score: %.1f",
                id, name, qualification, experience, score);
    }
}
