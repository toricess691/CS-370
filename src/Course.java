import java.util.ArrayList;
import java.util.List;

public class Course {

    private String courseID;
    private String courseName;
    private String description;
    private int units;
    private String semester;
    private Professor professor;
    private List<Review> reviews;

    public Course(String courseID, String courseName, String description,
                  int units, String semester, Professor professor) {

        if (units <= 0) {
            throw new IllegalArgumentException("Units must be greater than zero.");
        }

        this.courseID = courseID;
        this.courseName = courseName;
        this.description = description;
        this.units = units;
        this.semester = semester;
        this.professor = professor;
        this.reviews = new ArrayList<>();
    }

    public String getCourseID() {
        return courseID;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getDescription() {
        return description;
    }

    public int getUnits() {
        return units;
    }

    public String getSemester() {
        return semester;
    }

    public Professor getProfessor() {
        return professor;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void addReview(Review review) {
        if (review != null) {
            reviews.add(review);
        }
    }

    public double getAverageRating() {
        if (reviews.isEmpty()) {
            return 0.0;
        }

        int total = 0;

        for (Review r : reviews) {
            total += r.getRating();
        }

        return (double) total / reviews.size();
    }
}