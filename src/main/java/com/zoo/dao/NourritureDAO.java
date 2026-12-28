package com.zoo.dao;

import com.zoo.model.Nourriture;

import java.sql.*;
import java.util.*;

public class NourritureDAO {

    public void ajouter(Nourriture n) {
        String sql = "INSERT INTO nourriture (nom, type, quantite, unite) VALUES (?,?,?,?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, n.getNom());
            ps.setString(2, n.getType());
            ps.setDouble(3, n.getQuantite());
            ps.setString(4, n.getUnite());
            ps.executeUpdate();
        } catch (SQLException e) { System.out.println(e.getMessage()); }
    }

    public List<Nourriture> lister() {
        List<Nourriture> liste = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM nourriture")) {
            while (rs.next()) {
                liste.add(new Nourriture(
                        rs.getInt("id_nourriture"),
                        rs.getString("nom"),
                        rs.getString("type"),
                        rs.getDouble("quantite"),
                        rs.getString("unite")
                ));
            }
        } catch (SQLException e) { System.out.println(e.getMessage()); }
        return liste;
    }
}