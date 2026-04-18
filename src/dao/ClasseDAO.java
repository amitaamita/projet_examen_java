package dao;

import model.Classe;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClasseDAO {
    private Connection connection;

    // Le constructeur qui reçoit la connexion du serveur
    public ClasseDAO(Connection connection) {
        this.connection = connection;
    }

    public boolean save(Classe c) {
        String sql = "INSERT INTO classe(nom) VALUES (?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, c.getNom());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

  public void supprimer(int id) {
    String sql = "DELETE FROM classe WHERE id=?";
    try (PreparedStatement ps = connection.prepareStatement(sql)) {
        ps.setInt(1, id);
        ps.executeUpdate();
    } catch (SQLException e) { e.printStackTrace(); }
}
    
    public List<Classe> findAll() {
        List<Classe> list = new ArrayList<>();
        String sql = "SELECT * FROM classe";
        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Classe(rs.getInt("id"), rs.getString("nom")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void modifier(Classe c) {
        String sql = "UPDATE classe SET nom=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, c.getNom());
            ps.setInt(2, c.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}