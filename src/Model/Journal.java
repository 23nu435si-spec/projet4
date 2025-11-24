package Model;

import java.time.LocalDate;

public class Journal extends Document {
    private LocalDate dateParution;

    public Journal(String code, String titre, String auteur, LocalDate anneePublication, boolean disponibilite, int nbreExemplaires, LocalDate dateParution) {
        super(code, titre, auteur, anneePublication, disponibilite, nbreExemplaires);
        this.dateParution = dateParution;
    }

    public Journal() {}

    public LocalDate getDateParution() {
        return dateParution;
    }
    public void setDateParution(LocalDate dateParution) {
        this.dateParution = dateParution;
    }

    public void description() {
        System.out.println("---- Journal ----");
        System.out.println("Code : " + getCode());
        System.out.println("Titre : " + getTitre());
        System.out.println("Auteur : " + getAuteur());
        System.out.println("Année : " + getAnneePublication());
        System.out.println("Disponible : " + isDisponibilite());
        System.out.println("Exemplaires : " + getNbreExemplaires());
        System.out.println("Date Parution : " + dateParution);
    }
}
