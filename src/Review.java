import java.time.LocalDateTime;

public class Review {

    private int rating;
    private String comment;
    private LocalDateTime timestamp;
    private boolean isAnonymous;

    private Student author;
    private Course course;
    private Professor professor;

    public Review(Student author, Professor professor, Course course, int rating, String comment) {

        if (author == null) {
            throw new IllegalArgumentException("Author cannot be null.");
        }

        if (professor == null) {
            throw new IllegalArgumentException("Professor cannot be null.");
        }

        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null.");
        }

        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5.");
        }

        if (comment == null || comment.trim().isEmpty()) {
            throw new IllegalArgumentException("Comment cannot be empty.");
        }

        String[] words = comment.trim().split("\\s+");
        if (words.length > 500) {
            throw new IllegalArgumentException("Comment exceeds 500 word limit.");
        }

        this.author = author;
        this.professor = professor;
        this.course = course;
        this.rating = rating;
        this.comment = comment;
        this.timestamp = LocalDateTime.now();
        this.isAnonymous = true;
    }

    public int getRating() {
        return rating;
    }

    public String getComment() {
        return comment;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public boolean isAnonymous() {
        return isAnonymous;
    }

    public Student getAuthor() {
        return author;
    }

    public Course getCourse() {
        return course;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void editReview(int newRating, String newComment) {
        if (newRating < 1 || newRating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5.");
        }

        if (newComment == null || newComment.trim().isEmpty()) {
            throw new IllegalArgumentException("Comment cannot be empty.");
        }

        String[] words = newComment.trim().split("\\s+");
        if (words.length > 500) {
            throw new IllegalArgumentException("Comment exceeds 500 word limit.");
        }

        this.rating = newRating;
        this.comment = newComment;
        this.timestamp = LocalDateTime.now();
    }

    public void deleteReview() {
        System.out.println("Review deleted.");
    }
}