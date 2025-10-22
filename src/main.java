import java.sql.SQLException;

public class main {
    public static void main(String[] args) throws RuntimeException {
        try {
            Database db;
            db = new Database();
        } catch (SQLException e) {
            System.err.println("Errore database" + e.getMessage());  // possono essere non gestite i RunTime
        }
//test
    }
}