package dao;

import model.Formation;
import java.sql.*;
import java.util.*;

public class FormationDAO {

    private Connection connection;

    public FormationDAO(Connection connection) {
        this.connection = connection;
    }

    public boolean save(Formation f) {
        String sql = "INSERT INTO formation(nom, duree, prix) VALUES (?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, f.getNom());
            ps.setString(2, f.getDuree());
            ps.setDouble(3, f.getPrix());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) { 
            e.printStackTrace(); 
            return false;
        }
    }

   
    public List<Formation> findAll() {
        List<Formation> list = new ArrayList<>();
        String sql = "SELECT * FROM formation";
        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Formation(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("duree"),
                    rs.getDouble("prix")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void modifier(Formation f) {
        String sql = "UPDATE formation SET nom=?, duree=?, prix=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, f.getNom());
            ps.setString(2, f.getDuree());
            ps.setDouble(3, f.getPrix());
            ps.setInt(4, f.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void supprimer(int id) {
        String sql = "DELETE FROM formation WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}