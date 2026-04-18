package model;

public class Etudiant {
    private int id;
    private String nom;
    private String prenom;
    private int classeId;

    public Etudiant() {}

    public Etudiant(int id, String nom, String prenom, int classeId) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.classeId = classeId;
    }

    public Etudiant(String nom, String prenom, int classeId) {
        this.nom = nom;
        this.prenom = prenom;
        this.classeId = classeId;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public int getClasseId() { return classeId; }
}