package Model;

import java.time.LocalDate;

public abstract class Document {
    private String code;
    private String titre;
    private String auteur;
    private LocalDate anneePublication;
    private boolean disponibilite;
    private int nbreExemplaires;

    public Document(String code, String titre, String auteur, LocalDate anneePublication, boolean disponibilite, int nbreExemplaires) {
        this.code = code;
        this.titre = titre;
        this.auteur = auteur;
        this.anneePublication = anneePublication;
        this.disponibilite = disponibilite;
        this.nbreExemplaires = nbreExemplaires;
    }

    public Document() {}

    public String getCode() {
        return code;
    }
    public void setCode(String code) {
        this.code = code;
    }

    public String getTitre() {
        return titre;
    }
    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getAuteur() {
        return auteur;
    }
    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public LocalDate getAnneePublication() {
        return anneePublication;
    }
    public void setAnneePublication(LocalDate anneePublication) {
        this.anneePublication = anneePublication;
    }

    public boolean isDisponibilite() {
        return disponibilite;
    }
    public void setDisponibilite(boolean disponibilite) {
        this.disponibilite = disponibilite;
    }

    public int getNbreExemplaires() {
        return nbreExemplaires;
    }
    public void setNbreExemplaires(int nbreExemplaires) {
        this.nbreExemplaires = nbreExemplaires;
    }

    public abstract void description();
}
