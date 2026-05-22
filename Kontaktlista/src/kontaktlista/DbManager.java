package kontaktlista;

import java.sql.*;

/**
 * Klass som hanterar databasanslutning och SQL-frågor för kontakter.
 */
public class DbManager {
    private Connection conn = null;

    /**
     * Konstruktor som skapar en anslutning till MySQL-databasen.
     */
    public DbManager() {
        // Ändra dessa värden så de matchar din databas i phpMyAdmin
        String url = "jdbc:mysql://localhost:3306/";
        String dbName = "kontakt_db"; 
        String userName = "root";
        String password = "";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url + dbName, userName, password);
        } catch (SQLException e) {
            System.out.println("SQL Fel: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Drivrutin hittades inte: " + e.getMessage());
        }
    }

    /**
     * Kontrollerar om det finns en aktiv anslutning till databasen.
     * @return true om ansluten, annars false.
     */
    public boolean connected() {
        try {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }

    /**
     * Kopplar ned anslutningen till databasen.
     */
    public void disconnect() {
        try {
            if (conn != null) {
                conn.close();
                System.out.println("Anslutning avslutad.");
            }
        } catch (SQLException e) {
            System.out.println("Fel vid nedkoppling: " + e.getMessage());
        }
    }

    /**
     * Lägger till en ny kontakt i databasen.
     * @param kontakt Objektet som ska sparas.
     * @return Antal rader som påverkats.
     */
    public int insert(Kontakt kontakt) {
        int res = 0;
        if (connected()) {
            try {
                // SQL-fråga baserad på din Kontakt-klass
                String sql = "INSERT INTO kontakter(fornamn, efternamn, telefon) VALUES (?, ?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);

                stmt.setString(1, kontakt.getförnamn());
                stmt.setString(2, kontakt.getefternamn());
                stmt.setString(3, kontakt.gettelefon());

                res = stmt.executeUpdate();
                System.out.println("Kontakt sparad i databasen.");
            } catch (SQLException e) {
                System.out.println("Insert fel: " + e.getMessage());
            }
        }
        return res;
    }

    /**
     * Hämtar alla kontakter från databasen.
     * @return ResultSet med alla poster.
     */
    public ResultSet getAllData() {
        ResultSet rs = null;
        if (connected()) {
            try {
                Statement stmt = conn.createStatement();
                // Vi sorterar på efternamn för en snygg lista
                rs = stmt.executeQuery("SELECT * FROM kontakter ORDER BY efternamn");
            } catch (SQLException e) {
                System.out.println("Hämtningsfel: " + e.getMessage());
            }
        }
        return rs;
    }

    /**
     * Raderar en kontakt baserat på efternamn.
     * @param efternamn Efternamnet på kontakten som ska tas bort.
     */
    public void delete(String efternamn) {
        if (connected()) {
            try {
                String sql = "DELETE FROM kontakter WHERE efternamn = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, efternamn);
                int res = stmt.executeUpdate();
                System.out.println(res + " kontakt(er) raderade.");
            } catch (SQLException e) {
                System.out.println("Raderingsfel: " + e.getMessage());
            }
        }
    }
}