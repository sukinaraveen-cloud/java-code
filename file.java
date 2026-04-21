public class Main {
    public static void main(String[] args) {
        // Hardcoded password - Codacy will flag this
        String password = "admin123";
        String query = "SELECT * FROM users WHERE id=" + args[0]; // SQL injection
        System.out.println(password);
    }
}
