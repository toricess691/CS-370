import java.util.ArrayList;
import java.util.List;

public class UserService {

    private List<User> users;

    public UserService() {
        users = new ArrayList<>();
    }

    public void registerUser(User u) {
        if (u == null) {
            System.out.println("Registration failed: user is null.");
            return;
        }

        if (!validateEduEmail(u.getEmail())) {
            System.out.println("Registration failed: must use .edu email.");
            return;
        }

        if (findUserByEmail(u.getEmail()) != null) {
            System.out.println("Registration failed: user already exists.");
            return;
        }

        users.add(u);
        System.out.println("User registered successfully: " + u.getName());
    }

    public boolean authenticateUser(String email, String password) {
        User user = findUserByEmail(email);

        if (user == null) {
            return false;
        }

        if (!user.isActive()) {
            return false;
        }

        return user.checkPassword(password);
    }

    public User findUserByEmail(String email) {
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                return u;
            }
        }
        return null;
    }

    public void deactivateUser(User u) {
        if (u != null) {
            u.setActive(false);
            System.out.println("User account deactivated.");
        }
    }

    boolean validateEduEmail(String email) {
        return email != null && email.endsWith(".edu");
    }
}