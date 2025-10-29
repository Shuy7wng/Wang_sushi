import java.sql.SQLOutput;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Database db = null;
        try {
            db = Database.getInstance();

        } catch (Exception e) {
            System.err.println("Impossible to connect to database\n" + e.getMessage() + "\nExiting");
            System.exit(-1);
        }
        Scanner scanner = new Scanner(System.in);
        System.out.println("Inserisci il nome del piatto da inserire:");
        String piatto = scanner.nextLine();
        System.out.println("Inserisci il prezzo del piatto da inserire:");
        float prezzo = scanner.nextFloat();
        scanner.nextFloat();
        System.out.println("Inserisci la quantita del piatto da inserire;");
        int quantita = scanner.nextInt();
        scanner.nextLine();

        db.insert("Udon ', 5 , 1); DROP TABLE menu; -- ", 5,1);
            System.out.println("Piatto inserter con successo");
        System.out.println(db.selectAll());


    }
}