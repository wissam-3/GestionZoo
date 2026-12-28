package com.zoo.dao;

import com.zoo.model.SoinMedical;

import java.sql.*;
import java.util.*;

public class SoinMedicalDAO {

    public void ajouter(SoinMedical s) {
        String sql = "INSERT INTO soin_medical (id_animal, date_soin, description, traitement) VALUES (?,?,?,?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, s.getIdAnimal());
            ps.setTimestamp(2, Timestamp.valueOf(s.getDateSoin()));
            ps.setString(3, s.getDescription());
            ps.setString(4, s.getTraitement());
            ps.executeUpdate();
        } catch (SQLException e) { System.out.println(e.getMessage()); }
    }

    public List<SoinMedical> lister() {
        List<SoinMedical> liste = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM soin_medical")) {
            while (rs.next()) {
                liste.add(new SoinMedical(
                        rs.getInt("id_soin"),
                        rs.getString("id_animal"),
                        rs.getTimestamp("date_soin").toLocalDateTime(),
                        rs.getString("description"),
                        rs.getString("traitement")
                ));
            }
        } catch (SQLException e) { System.out.println(e.getMessage()); }
        return liste;
    }
}