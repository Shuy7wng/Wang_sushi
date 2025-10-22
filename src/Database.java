import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Ci saranno dei warring pero è normale per delle sotto librerie

public class Database {
    //Connetti
    //Query
    private Connection connection;

    public Database() throws SQLException {
        String url = "jdbc:sqlite:database/sushi.db";   // Lo crea se non c'è
        connection = DriverManager.getConnection(url);
        // Gestione eccezione in cui propaga perche cosi se non ha la connessione non crea l'istanza
        System.out.println("Connected to database");
    }
}
