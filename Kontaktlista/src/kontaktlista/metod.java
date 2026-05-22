/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontaktlista;

import java.util.Scanner;

/**
 *
 * @author artko01
 */
public class metod {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Kontakt[] konLista = new Kontakt[100];
        int antal = 0;
        int val = 1;
        Kontakt kon;

        do {
         
            System.out.println("1. Ny kontakt");
                System.out.println("2. Skriv ut förnamn först");
                System.out.println("3. Skriv ut efternamn först");
                System.out.println("0. Avsluta");
            val = input.nextInt();
            input.nextLine();
       
     
        switch (val){
           
            case 0:
                break;
           
            case 1:
             
            System.out.println("Skriv din information nedan: ");
            System.out.print("förnamn: ");
            String förnamn = input.nextLine();
            System.out.print("efternamn: ");
            String efternamn = input.nextLine();
            System.out.print("telefon nummer: ");
            String telefon = input.nextLine();

            kon = new Kontakt(förnamn, efternamn, telefon);
            konLista[antal] = kon;

            antal++;
            break;
           
            case 2:
            for (int i = 0; antal > i; i++)
                System.out.println(konLista[i].getförnamn() + ", " + konLista[i].getefternamn() + ", " + konLista[i].gettelefon());
                break;
               
                case 3:
                for (int i = 0; antal > i; i++)
                System.out.println(konLista[i].getefternamn() + ", " + konLista[i].getförnamn() + ", " + konLista[i].gettelefon());
        }
        }
        while (antal < 100 && val != 0);
       
     
    }

}