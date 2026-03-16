public class User {

    private int userId;
    private String name;
    private String email;
    private String passwordHash;
    private UserRole role;
    private boolean isActive;

    public User(int userId, String name, String email, String password, UserRole role) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.passwordHash = hashPassword(password);
        this.role = role;
        this.isActive = true;
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public UserRole getRole() {
        return role;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        this.isActive = active;
    }

    public boolean checkPassword(String password) {
        return passwordHash.equals(hashPassword(password));
    }

    public void updatePassword(String newPassword) {
        this.passwordHash = hashPassword(newPassword);
    }

    private String hashPassword(String raw) {
        return raw + "_hashed";
    }
}