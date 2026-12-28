package com.zoo.dao;

import com.zoo.model.Enclos;
import com.zoo.model.TypeEnclos;

import java.sql.*;
import java.util.*;

public class EnclosDAO {

    public void ajouter(Enclos e) {
        String sql = "INSERT INTO enclos (nom, capacite_max, superficie, type_enclos) VALUES (?,?,?,?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, e.getNom());
            ps.setInt(2, e.getCapaciteMax());
            ps.setDouble(3, e.getSuperficie());
            ps.setString(4, e.getTypeEnclos().name());
            ps.executeUpdate();
        } catch (SQLException ex) { System.out.println(ex.getMessage()); }
    }

    public List<Enclos> lister() {
        List<Enclos> liste = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM enclos ORDER BY id_enclos")) {
            while (rs.next()) {
                liste.add(new Enclos(
                        rs.getInt("id_enclos"),
                        rs.getString("nom"),
                        rs.getInt("capacite_max"),
                        rs.getDouble("superficie"),
                        TypeEnclos.valueOf(rs.getString("type_enclos"))
                ));
            }
        } catch (SQLException ex) { System.out.println(ex.getMessage()); }
        return liste;
    }

    public void supprimer(int id) {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM enclos WHERE id_enclos = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) { System.out.println(ex.getMessage()); }
    }
}