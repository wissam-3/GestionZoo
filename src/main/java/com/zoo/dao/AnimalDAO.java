package com.zoo.dao;

import com.zoo.model.*;

import java.sql.*;
import java.util.*;

public class AnimalDAO {

    public void ajouter(Animal a) {
        String sql = """
            INSERT INTO animal (id, nom, age, poids, espece, sexe, type_animal,
                                a_des_poils, est_venimeux, envergure, type_eau)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, a.getId());
            ps.setString(2, a.getNom());
            ps.setInt(3, a.getAge());
            ps.setDouble(4, a.getPoids());
            ps.setString(5, a.getEspece());
            ps.setString(6, a.getSexe());
            ps.setString(7, a.getTypeAnimal());

            ps.setNull(8, Types.BOOLEAN);
            ps.setNull(9, Types.BOOLEAN);
            ps.setNull(10, Types.DOUBLE);
            ps.setNull(11, Types.VARCHAR);

            if (a instanceof Mammifere m) ps.setBoolean(8, m.isADesPoils());
            if (a instanceof Reptile r) ps.setBoolean(9, r.isEstVenimeux());
            if (a instanceof Oiseau o) ps.setDouble(10, o.getEnvergure());
            if (a instanceof Poisson p) ps.setString(11, p.getTypeEau());

            ps.executeUpdate();
            System.out.println("✅ " + a.getNom() + " ajouté en base.");
        } catch (SQLException e) { System.err.println(e.getMessage()); }
    }

    public boolean supprimer(String id) {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM animal WHERE id = ?")) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    public List<Animal> chargerTous() {
        List<Animal> liste = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM animal")) {
            while (rs.next()) {
                Animal a = mapper(rs);
                if (a != null) liste.add(a);
            }
        } catch (SQLException e) { System.err.println(e.getMessage()); }
        return liste;
    }

    public Optional<Animal> rechercherParId(String id) {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM animal WHERE id = ?")) {
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.ofNullable(mapper(rs));
        } catch (SQLException e) { }
        return Optional.empty();
    }

    private Animal mapper(ResultSet rs) throws SQLException {
        String type = rs.getString("type_animal");
        return switch (type) {
            case "Mammifère" -> new Mammifere(rs.getString("id"), rs.getString("nom"), rs.getInt("age"),
                    rs.getDouble("poids"), rs.getString("espece"), rs.getString("sexe"), rs.getBoolean("a_des_poils"));
            case "Reptile" -> new Reptile(rs.getString("id"), rs.getString("nom"), rs.getInt("age"),
                    rs.getDouble("poids"), rs.getString("espece"), rs.getString("sexe"), rs.getBoolean("est_venimeux"));
            case "Oiseau" -> new Oiseau(rs.getString("id"), rs.getString("nom"), rs.getInt("age"),
                    rs.getDouble("poids"), rs.getString("espece"), rs.getString("sexe"), rs.getDouble("envergure"));
            case "Poisson" -> new Poisson(rs.getString("id"), rs.getString("nom"), rs.getInt("age"),
                    rs.getDouble("poids"), rs.getString("espece"), rs.getString("sexe"), rs.getString("type_eau"));
            default -> null;
        };
    }
}