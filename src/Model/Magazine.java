package Model;

import java.time.LocalDate;

public class Magazine extends Document {
    private int numEdition;

    public Magazine(String code, String titre, String auteur, LocalDate anneePublication, boolean disponibilite, int nbreExemplaires, int numEdition) {
        super(code, titre, auteur, anneePublication, disponibilite, nbreExemplaires);
        this.numEdition = numEdition;
    }

    public Magazine() {}

    public int getNumEdition() {
        return numEdition;
    }
    public void setNumEdition(int numEdition) {
        this.numEdition = numEdition;
    }

    public void description() {
        System.out.println("---- Magazine ----");
        System.out.println("Code : " + getCode());
        System.out.println("Titre : " + getTitre());
        System.out.println("Auteur : " + getAuteur());
        System.out.println("Année : " + getAnneePublication());
        System.out.println("Disponible : " + isDisponibilite());
        System.out.println("Exemplaires : " + getNbreExemplaires());
        System.out.println("Num Edition : " + numEdition);
    }
}

