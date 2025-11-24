package App;

import Model.*;
import Service.GestionDocuments;

import java.time.Duration;
import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        GestionDocuments gestion = new GestionDocuments();
        int choix;

        do {
            afficherMenu();
            choix = lireInt("Votre choix: ");

            switch (choix) {
                case 1 -> creerDocument(gestion);
                case 2 -> lireDocument(gestion);
                case 3 -> modifierDocument(gestion);
                case 4 -> supprimerDocument(gestion);
                case 5 -> gestion.afficherTous();
                case 0 -> System.out.println("Au revoir !");
                default -> System.out.println("Choix invalide.");
            }
        } while (choix != 0);

        scanner.close();
    }

    // ----- Menu -----
    private static void afficherMenu() {
        System.out.println("\n=== MENU BIBLIOTHEQUE ===");
        System.out.println("1. Créer un document");
        System.out.println("2. Consulter un document");
        System.out.println("3. Modifier un document");
        System.out.println("4. Supprimer un document");
        System.out.println("5. Afficher tous les documents");
        System.out.println("0. Quitter");
    }

    // ----- CRUD -----
    private static void creerDocument(GestionDocuments gestion) {
        System.out.println("\nType de document (livre/journal/magazine/disque): ");
        String type = scanner.nextLine().trim().toLowerCase();

        String code = lireString("Code: ");
        String titre = lireString("Titre: ");
        String auteur = lireString("Auteur: ");
        LocalDate annee = lireDate("Année de publication (yyyy-mm-dd): ");
        boolean dispo = lireBoolean("Disponible (true/false): ");
        int exemplaires = lireInt("Nombre d'exemplaires: ");

        Document doc;
        switch (type) {
            case "livre" -> {
                int pages = lireInt("Nombre de pages: ");
                doc = new Livre(code, titre, auteur, annee, dispo, exemplaires, pages);
            }
            case "journal" -> {
                LocalDate parution = lireDate("Date de parution (yyyy-mm-dd): ");
                doc = new Journal(code, titre, auteur, annee, dispo, exemplaires, parution);
            }
            case "magazine" -> {
                int numEdition = lireInt("Numéro d'édition: ");
                doc = new Magazine(code, titre, auteur, annee, dispo, exemplaires, numEdition);
            }
            case "disque" -> {
                int minutes = lireInt("Durée (minutes): ");
                doc = new Disque(code, titre, auteur, annee, dispo, exemplaires, Duration.ofMinutes(minutes));
            }
            default -> {
                System.out.println("Type inconnu. Création annulée.");
                return;
            }
        }
        gestion.ajouter(doc);
    }

    private static void lireDocument(GestionDocuments gestion) {
        String code = lireString("Code du document à consulter: ");
        Document doc = gestion.lire(code);
        if (doc == null) {
            System.out.println("Document introuvable.");
        } else {
            doc.description();
        }
    }

    private static void modifierDocument(GestionDocuments gestion) {
        String code = lireString("Code du document à modifier: ");
        Document existant = gestion.lire(code);
        if (existant == null) {
            System.out.println("Document introuvable.");
            return;
        }

        System.out.println("Type d’origine: " + existant.getClass().getSimpleName());
        System.out.println("Modifier en (livre/journal/magazine/disque) ou entrer pour conserver:");
        String type = scanner.nextLine().trim().toLowerCase();
        if (type.isBlank()) {
            // Conserver le type existant
            type = existant.getClass().getSimpleName().toLowerCase();
        }

        String titre = lireString("Nouveau titre: ");
        String auteur = lireString("Nouvel auteur: ");
        LocalDate annee = lireDate("Nouvelle année (yyyy-mm-dd): ");
        boolean dispo = lireBoolean("Disponible (true/false): ");
        int exemplaires = lireInt("Nombre d'exemplaires: ");

        Document nouveau;
        switch (type) {
            case "livre" -> {
                int pages = lireInt("Nombre de pages: ");
                nouveau = new Livre(code, titre, auteur, annee, dispo, exemplaires, pages);
            }
            case "journal" -> {
                LocalDate parution = lireDate("Date de parution (yyyy-mm-dd): ");
                nouveau = new Journal(code, titre, auteur, annee, dispo, exemplaires, parution);
            }
            case "magazine" -> {
                int numEdition = lireInt("Numéro d'édition: ");
                nouveau = new Magazine(code, titre, auteur, annee, dispo, exemplaires, numEdition);
            }
            case "disque" -> {
                int minutes = lireInt("Durée (minutes): ");
                nouveau = new Disque(code, titre, auteur, annee, dispo, exemplaires, Duration.ofMinutes(minutes));
            }
            default -> {
                System.out.println("Type inconnu. Modification annulée.");
                return;
            }
        }

        gestion.modifier(code, nouveau);
    }

    private static void supprimerDocument(GestionDocuments gestion) {
        String code = lireString("Code du document à supprimer: ");
        gestion.supprimer(code);
    }

    // ----- Helpers saisie -----
    private static String lireString(String prompt) {
        System.out.print(prompt);
        String s = scanner.nextLine().trim();
        if (s.isBlank()) {
            System.out.println("Entrée vide, réessayez.");
            return lireString(prompt);
        }
        return s;
    }

    private static int lireInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String line = scanner.nextLine().trim();
                return Integer.parseInt(line);
            } catch (NumberFormatException | InputMismatchException e) {
                System.out.println("Nombre invalide, réessayez.");
            }
        }
    }

    private static boolean lireBoolean(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = scanner.nextLine().trim().toLowerCase();
            if (s.equals("true") || s.equals("vrai") || s.equals("1") || s.equals("oui")) return true;
            if (s.equals("false") || s.equals("faux") || s.equals("0") || s.equals("non")) return false;
            System.out.println("Valeur booléenne invalide, réessayez (true/false).");
        }
    }

    private static LocalDate lireDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = scanner.nextLine().trim();
            try {
                return LocalDate.parse(s);
            } catch (Exception e) {
                System.out.println("Format de date invalide, attendu yyyy-mm-dd. Réessayez.");
            }
        }
    }
}
