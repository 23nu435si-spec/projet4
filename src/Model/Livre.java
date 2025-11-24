package Model;

import java.time.LocalDate;

public class Livre extends Document {
    private int nbrePages;

    public Livre(String code, String titre, String auteur, LocalDate anneePublication, boolean disponibilite, int nbreExemplaires, int nbrePages) {
        super(code, titre, auteur, anneePublication, disponibilite, nbreExemplaires);
        this.nbrePages = nbrePages;
    }

    public Livre() {}

    public int getNbrePages() {
        return nbrePages;
    }
    public void setNbrePages(int nbrePages) {
        this.nbrePages = nbrePages;
    }

    public void description() {
        System.out.println("---- Livre ----");
        System.out.println("Code : " + getCode());
        System.out.println("Titre : " + getTitre());
        System.out.println("Auteur : " + getAuteur());
        System.out.println("Année : " + getAnneePublication());
        System.out.println("Disponible : " + isDisponibilite());
        System.out.println("Exemplaires : " + getNbreExemplaires());
        System.out.println("Pages : " + nbrePages);
    }
}
