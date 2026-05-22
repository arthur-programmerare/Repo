/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontaktlista;

/**
 *
 * @author artko01
 */
public class Kontakt {

    private String förnamn;
    private String efternamn;
    private String telefon;

    public Kontakt(String f, String e, String t) {
        this.efternamn = e;
        this.förnamn = f;
        this.telefon = t;
    }

    public Kontakt(String f, String e) {
        this.förnamn = f;
        this.efternamn = e;
        this.telefon = "";
    }

    public void setEfternamn(String e) {
        this.efternamn = e;
    }
    public String getförnamn(){
        return this.förnamn;
    }

    public String getefternamn(){
        return this.efternamn;
    }
    public String gettelefon(){
        return this.telefon;
    }
}

