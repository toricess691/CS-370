public class Student extends User {

    private String major;
    private int graduationYear;

    public Student(int userId, String name, String email, String password,
                   String major, int graduationYear) {
        super(userId, name, email, password, UserRole.STUDENT);
        this.major = major;
        this.graduationYear = graduationYear;
    }

    public String getMajor() {
        return major;
    }

    public int getGraduationYear() {
        return graduationYear;
    }

    public void submitReview(Review r) {
        if (r != null) {
            System.out.println(getName() + " submitted a review.");
        }
    }

    public void editReview(Review r) {
        if (r != null) {
            System.out.println(getName() + " edited a review.");
        }
    }

    public void deleteReview(Review r) {
        if (r != null) {
            System.out.println(getName() + " deleted a review.");
        }
    }

    public void createPost() {
        System.out.println(getName() + " created a post.");
    }

    public void sendMessage() {
        System.out.println(getName() + " sent a message.");
    }
}