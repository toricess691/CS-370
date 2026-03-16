public class MainTest {

    public static void main(String[] args) {

        System.out.println("Starting system test...\n");

        UserService userService = new UserService();

        Student student = new Student(
                1,
                "Matt",
                "matt@csusm.edu",
                "password123",
                "Computer Science",
                2027
        );

        Professor professor = new Professor(
                2,
                "Dr. Smith",
                "smith@csusm.edu",
                "profpass",
                "Computer Science",
                "Science Hall 201"
        );

        Admin admin = new Admin(
                3,
                "Admin User",
                "admin@csusm.edu",
                "adminpass",
                1
        );

        userService.registerUser(student);
        userService.registerUser(professor);
        userService.registerUser(admin);

        boolean login = userService.authenticateUser("matt@csusm.edu", "password123");
        System.out.println("Login successful: " + login);

        Course course = new Course(
                "CS111",
                "Intro to Computer Science",
                "Basic programming course",
                3,
                "Fall 2026",
                professor
        );

        Review review = new Review(
                student,
                professor,
                course,
                5,
                "Great professor and very clear lectures."
        );

        course.addReview(review);
        student.submitReview(review);

        System.out.println("\nCourse: " + course.getCourseName());
        System.out.println("Professor: " + professor.getName());
        System.out.println("Average Rating: " + course.getAverageRating());

        System.out.println("\nReview Comment:");
        System.out.println(review.getComment());

        admin.banUser(student);

        System.out.println("\nStudent active after admin action: " + student.isActive());
        System.out.println("\nSystem test completed.");
    }
}