package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Note;

public class NoteDAO {
    private Connection connection;

    
    public NoteDAO(Connection connection) {
        this.connection = connection;
    }

public boolean save(Note note) {
   
    String sql = "INSERT INTO note (nom, prenom, matiere, valeur_note, classe) VALUES (?, ?, ?, ?, ?)";
    try (PreparedStatement ps = connection.prepareStatement(sql)) {
        ps.setString(1, note.getNomEtudiant()); 
        ps.setString(2, note.getPrenomEtudiant());
        ps.setString(3, note.getMatiere());
        ps.setDouble(4, note.getValeur()); 
        ps.setString(5, note.getClasse());
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        System.err.println("ERREUR AJOUT NOTE : " + e.getMessage());
        return false;
    }
}
    
    public boolean update(Note n) {
        String sql = "UPDATE note SET nom = ?, prenom = ?, matiere = ?, valeur_note = ?, classe = ? WHERE id = ?";
        
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            System.out.println("DEBUG DAO: Modification ID -> " + n.getIdNote());
            ps.setString(1, n.getNomEtudiant());
            ps.setString(2, n.getPrenomEtudiant());
            ps.setString(3, n.getMatiere());
            ps.setDouble(4, n.getValeur());
            ps.setString(5, n.getClasse());
            ps.setInt(6, n.getIdNote());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

   public boolean delete(int id) {
    String sql = "DELETE FROM note WHERE id = ?"; 
    try (PreparedStatement ps = connection.prepareStatement(sql)) {
        ps.setInt(1, id);
        int rows = ps.executeUpdate();
        
       
        System.out.println("SQL DELETE - ID: " + id + " | Lignes touchées: " + rows);
        
        return rows > 0; 
    } catch (SQLException e) {
        System.err.println("ERREUR SQL DELETE: " + e.getMessage());
        return false;
    }
}
    // 4. Récupérer toutes les notes
    public List<Note> getAll() {
        List<Note> liste = new ArrayList<>();
        String sql = "SELECT * FROM note";

        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Note note = new Note();
                note.setIdNote(rs.getInt("id"));
                note.setNomEtudiant(rs.getString("nom"));
                note.setPrenomEtudiant(rs.getString("prenom"));
                note.setMatiere(rs.getString("matiere"));
                note.setValeur(rs.getDouble("valeur_note"));
                note.setClasse(rs.getString("classe"));
                
                liste.add(note);
            }
        } catch (SQLException e) {
            System.err.println("Erreur récupération : " + e.getMessage());
            e.printStackTrace();
        }
        return liste;
    }
}