package project;

public class JobPosition {
    private String title;
    private String qualification;
    private double minExperience;

    public JobPosition(String title, String qualification, double minExperience) {
        this.title = title;
        this.qualification = qualification;
        this.minExperience = minExperience;
    }

    public String getTitle() {
        return title;
    }

    public String getQualification() {
        return qualification;
    }

    public double getMinExperience() {
        return minExperience;
    }

    @Override
    public String toString() {
        return "Job Title: " + title + " | Qualification: " + qualification + " | Min Exp: " + minExperience + " yrs";
    }
}
