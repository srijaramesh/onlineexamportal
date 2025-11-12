
public class User {
    String username;
    String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public boolean login(String username, String password) {
        // Simple check (you can extend this to file/database login later)
        return this.username.equals(username) && this.password.equals(password);
    }
}
