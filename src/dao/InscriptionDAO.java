package dao;

import model.Inscription;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InscriptionDAO {
    
    private Connection connection;

    public InscriptionDAO(Connection connection) {
        this.connection = connection;
    }

    public boolean save(Inscription ins) {
        String sql = "INSERT INTO inscription (idEtudiant, idFormation, dateInscription, montant) VALUES (?, ?, ?, ?)";
      
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, ins.getIdEtudiant());
            ps.setInt(2, ins.getIdFormation());
            ps.setString(3, ins.getDateInscription()); 
            ps.setString(4, ins.getMontant());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erreur SQL lors de l'inscription : " + e.getMessage());
            return false;
        }
    }

    public boolean update(Inscription ins) {
        String sql = "UPDATE inscription SET idEtudiant=?, idFormation=?, dateInscription=?, montant=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, ins.getIdEtudiant());
            ps.setInt(2, ins.getIdFormation());
            ps.setString(3, ins.getDateInscription());
            ps.setString(4, ins.getMontant());
            ps.setInt(5, ins.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int idInsc) {
        String sql = "DELETE FROM inscription WHERE id = ?"; 
       
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, idInsc);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("ERREUR SQL SERVEUR : " + e.getMessage());
            return false;
        }
    }

    // 4. RÉCUPÉRER TOUTES LES INSCRIPTIONS (CORRIGÉ)
    public List<Inscription> findAll() {
        List<Inscription> liste = new ArrayList<>();
        // On ajoute e.prenom à la sélection
        String sql = "SELECT i.*, e.nom AS nomEtu, e.prenom AS prenomEtu, f.nom AS nomForm " +
                     "FROM inscription i " +
                     "JOIN etudiant e ON i.idEtudiant = e.id " +
                     "JOIN formation f ON i.idFormation = f.id";
        
        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            while (rs.next()) {
                Inscription ins = new Inscription();
                ins.setId(rs.getInt("id"));
                ins.setIdEtudiant(rs.getInt("idEtudiant"));
                ins.setIdFormation(rs.getInt("idFormation"));
                ins.setDateInscription(rs.getString("dateInscription"));
                ins.setMontant(rs.getString("montant"));
                
                // On remplit les informations de l'étudiant
                ins.setNomEtudiant(rs.getString("nomEtu"));
                ins.setPrenomEtudiant(rs.getString("prenomEtu")); // <-- TRÈS IMPORTANT
                
                // On remplit le nom de la formation
                ins.setNomFormation(rs.getString("nomForm"));
                
                liste.add(ins);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
}