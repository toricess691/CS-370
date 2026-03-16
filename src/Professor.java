public class Professor extends User {

    private String department;
    private String officeLocation;
    private float avgOverall;

    public Professor(int userId, String name, String email, String password,
                     String department, String officeLocation) {
        super(userId, name, email, password, UserRole.PROFESSOR);
        this.department = department;
        this.officeLocation = officeLocation;
        this.avgOverall = 0.0f;
    }

    public String getDepartment() {
        return department;
    }

    public String getOfficeLocation() {
        return officeLocation;
    }

    public float getAverageRating() {
        return avgOverall;
    }

    public void setAverageRating(float avgOverall) {
        this.avgOverall = avgOverall;
    }

    public float calculateAverageRating() {
        return avgOverall;
    }
}