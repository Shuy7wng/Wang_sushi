public class main {
    public static void main(String[] args) {
        Database db = null;
        try {
            db = Database.getInstance();

        } catch (Exception e) {
            System.err.println("Impossible to connect to database\n" + e.getMessage() + "\nExiting");
            System.exit(-1);
        }

        db.insert("Udon ", 5 , 1);
        System.out.println("Piatto inserito con successo");
        System.out.println(db.selectAll());


    }
}