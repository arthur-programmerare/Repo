package kontaktlista;

import java.util.Scanner;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Kontaktlista {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        DbManager db = new DbManager(); // Skapar anslutningen direkt

        int val = 1;

        // Kontrollera anslutning innan start
        if (!db.connected()) {
            System.out.println("Kunde inte starta programmet utan databasanslutning.");
            return;
        }

        do {
            System.out.println("\n1. Ny kontakt");
            System.out.println("2. Skriv ut förnamn först");
            System.out.println("3. Skriv ut efternamn först");
            System.out.println("4. Radera kontakt (efternamn)");
            System.out.println("0. Avsluta");
            System.out.print("Välj: ");
            val = input.nextInt();
            input.nextLine();

            switch (val) {
                case 1:
                    System.out.print("Förnamn: ");
                    String f = input.nextLine();
                    System.out.print("Efternamn: ");
                    String e = input.nextLine();
                    System.out.print("Telefon: ");
                    String t = input.nextLine();

                    db.insert(new Kontakt(f, e, t));
                    break;

                case 2:
                    printList(db.getAllData(), true);
                    break;

                case 3:
                    printList(db.getAllData(), false);
                    break;

                case 4:
                    System.out.print("Ange efternamn på kontakten som ska raderas: ");
                    String namnAttRadera = input.nextLine();
                    db.delete(namnAttRadera);
                    break;
                
                case 0:
                    db.disconnect(); // Stäng anslutningen snyggt
                    break;
            }
        } while (val != 0);
    }

    /**
     * Hjälpmetod för att skriva ut innehållet i ett ResultSet
     */
    private static void printList(ResultSet rs, boolean fornamnFirst) {
        try {
            if (rs == null) return;
            System.out.println("\n--- KONTAKTLISTA ---");
            while (rs.next()) {
                String f = rs.getString("fornamn");
                String e = rs.getString("efternamn");
                String t = rs.getString("telefon");
                
                if (fornamnFirst) {
                    System.out.println(f + " " + e + ", Tel: " + t);
                } else {
                    System.out.println(e + ", " + f + ", Tel: " + t);
                }
            }
        } catch (SQLException e) {
            System.out.println("Fel vid utskrift: " + e.getMessage());
        }
    }
}