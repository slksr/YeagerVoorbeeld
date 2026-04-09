package nl.han.slksr.model;

public class Speler {
    private final String spelerNaam;
    private static int aantalSpelers = 0;


    public Speler(String spelerNaam) {
        this.spelerNaam = spelerNaam;
        aantalSpelers++;
    }

    public String getSpelerNaam() {
        return spelerNaam;
    }

    public static int getAantalSpelers() {
        return aantalSpelers;
    }
}
