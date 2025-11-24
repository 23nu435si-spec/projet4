package Model;

import java.time.Duration;
import java.time.LocalDate;

public class Disque extends Document {
    private Duration duree;

    public Disque(String code, String titre, String auteur, LocalDate anneePublication, boolean disponibilite, int nbreExemplaires, Duration duree) {
        super(code, titre, auteur, anneePublication, disponibilite, nbreExemplaires);
        this.duree = duree;
    }

    public Disque() {}

    public Duration getDuree() {
        return duree;
    }
    public void setDuree(Duration duree) {
        this.duree = duree;
    }

    public void description() {
        System.out.println("---- Disque ----");
        System.out.println("Code : " + getCode());
        System.out.println("Titre : " + getTitre());
        System.out.println("Auteur : " + getAuteur());
        System.out.println("Année : " + getAnneePublication());
        System.out.println("Disponible : " + isDisponibilite());
        System.out.println("Exemplaires : " + getNbreExemplaires());
        System.out.println("Durée : " + duree);
    }
}
