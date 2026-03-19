import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class DatabaseConnection {
    private static String URL = "jdbc:postgresql://localhost:5432/college_admission";
    private static String USER = "postgres";
    private static String PASSWORD = "postgres";

    static {
        try (BufferedReader br = new BufferedReader(new FileReader(".env"))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty() || line.startsWith("#")) continue;
                String[] parts = line.split("=", 2);
                if (parts.length == 2) {
                    if (parts[0].trim().equals("DB_URL")) URL = parts[1].trim();
                    if (parts[0].trim().equals("DB_USER")) USER = parts[1].trim();
                    if (parts[0].trim().equals("DB_PASSWORD")) PASSWORD = parts[1].trim();
                }
            }
        } catch (IOException e) {
            System.err.println("Notice: Could not load .env file, falling back to defaults. " + e.getMessage());
        }
    }

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
