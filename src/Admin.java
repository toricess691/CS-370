public class Admin extends User {

    private int adminLevel;

    public Admin(int userId, String name, String email, String password, int adminLevel) {
        super(userId, name, email, password, UserRole.ADMIN);
        this.adminLevel = adminLevel;
    }

    public int getAdminLevel() {
        return adminLevel;
    }

    public void removeReview() {
        System.out.println("Admin removed a review.");
    }

    public void banUser(User u) {
        if (u != null) {
            u.setActive(false);
            System.out.println("Admin banned user: " + u.getName());
        }
    }

    public void resolveFlag() {
        System.out.println("Admin resolved a flag.");
    }
}