package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Paiement;

public class PaiementDAO {
    
    private Connection connection;

    public PaiementDAO(Connection connection) {
        this.connection = connection;
    }

    // Méthode pour enregistrer un paiement
    public boolean save(Paiement p) {
        String sql = "INSERT INTO paiement (id_inscription, nom, prenom, formation, montant, date_paiement) VALUES (?, ?, ?, ?, ?, NOW())";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            
            ps.setInt(1, p.getIdInscription());
            ps.setString(2, p.getNom());
            ps.setString(3, p.getPrenom());
            ps.setString(4, p.getFormation());
            ps.setDouble(5, p.getMontant());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Méthode pour modifier un paiement existant
    public boolean update(Paiement p) {
        String sql = "UPDATE paiement SET id_inscription=?, nom=?, prenom=?, formation=?, montant=? WHERE id_paiement=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            
            ps.setInt(1, p.getIdInscription());
            ps.setString(2, p.getNom());
            ps.setString(3, p.getPrenom());
            ps.setString(4, p.getFormation());
            ps.setDouble(5, p.getMontant());
            ps.setInt(6, p.getId());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Méthode pour supprimer un paiement
    public boolean delete(int idPaiement) {
        String sql = "DELETE FROM paiement WHERE id_paiement = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, idPaiement);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Récupère tous les paiements (findAll)
     */
    public List<Paiement> findAll() {
        List<Paiement> liste = new ArrayList<>();
        String sql = "SELECT id_paiement, id_inscription, nom, prenom, formation, montant, date_paiement FROM paiement";

        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Paiement p = new Paiement();
                p.setId(rs.getInt("id_paiement"));
                p.setIdInscription(rs.getInt("id_inscription"));
                p.setNom(rs.getString("nom")); 
                p.setPrenom(rs.getString("prenom"));
                p.setFormation(rs.getString("formation"));
                p.setMontant(rs.getDouble("montant"));
                p.setDatePaiement(rs.getString("date_paiement"));
                
                liste.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
}