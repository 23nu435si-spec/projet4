package Service;

import Model.Document;

import java.util.ArrayList;
import java.util.List;

public class GestionDocuments {
    private final List<Document> documents;

    public GestionDocuments() {
        this.documents = new ArrayList<>();
    }

    public boolean ajouter(Document doc) {
        if (doc == null || doc.getCode() == null || doc.getCode().isBlank()) {
            System.out.println("Erreur: document invalide.");
            return false;
        }
        if (existe(doc.getCode())) {
            System.out.println("Erreur: un document avec ce code existe déjà.");
            return false;
        }
        documents.add(doc);
        System.out.println("Document ajouté avec succès.");
        return true;
    }

    public Document lire(String code) {
        if (code == null) return null;
        for (Document d : documents) {
            if (code.equals(d.getCode())) {
                return d;
            }
        }
        return null;
    }

    public boolean modifier(String code, Document nouveauDoc) {
        if (code == null || nouveauDoc == null) {
            System.out.println("Erreur: paramètres invalides.");
            return false;
        }
        for (int i = 0; i < documents.size(); i++) {
            if (code.equals(documents.get(i).getCode())) {
                // On conserve le code d’origine
                nouveauDoc.setCode(code);
                documents.set(i, nouveauDoc);
                System.out.println("Document modifié avec succès.");
                return true;
            }
        }
        System.out.println("Document introuvable.");
        return false;
    }

    public boolean supprimer(String code) {
        if (code == null) return false;
        for (int i = 0; i < documents.size(); i++) {
            if (code.equals(documents.get(i).getCode())) {
                documents.remove(i);
                System.out.println("Document supprimé avec succès.");
                return true;
            }
        }
        System.out.println("Document introuvable.");
        return false;
    }

    public void afficherTous() {
        if (documents.isEmpty()) {
            System.out.println("Aucun document enregistré.");
            return;
        }
        System.out.println("---- Liste des documents ----");
        for (Document d : documents) {
            d.description();
        }
    }

    public boolean existe(String code) {
        return lire(code) != null;
    }

    public int taille() {
        return documents.size();
    }
}
