package com.zoo.dao;

import com.zoo.model.Repas;

import java.sql.*;
import java.util.*;

public class RepasDAO {

    public void ajouter(Repas r) {
        String sql = "INSERT INTO repas (id_animal, id_nourriture, date_repas, quantite) VALUES (?,?,?,?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, r.getIdAnimal());
            ps.setInt(2, r.getIdNourriture());
            ps.setTimestamp(3, Timestamp.valueOf(r.getDateRepas()));
            ps.setDouble(4, r.getQuantite());
            ps.executeUpdate();
        } catch (SQLException e) { System.out.println(e.getMessage()); }
    }

    public List<Repas> lister() {
        List<Repas> liste = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM repas")) {
            while (rs.next()) {
                liste.add(new Repas(
                        rs.getInt("id_repas"),
                        rs.getString("id_animal"),
                        rs.getInt("id_nourriture"),
                        rs.getTimestamp("date_repas").toLocalDateTime(),
                        rs.getDouble("quantite")
                ));
            }
        } catch (SQLException e) { System.out.println(e.getMessage()); }
        return liste;
    }
}