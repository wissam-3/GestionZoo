package com.zoo.dao;

import com.zoo.model.*;

import java.sql.*;
import java.time.LocalDate;
import java.util.*;

public class EmployeDAO {

    public List<Employe> chargerTous() {
        List<Employe> liste = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM employes ORDER BY id_employe")) {
            while (rs.next()) {
                int id = rs.getInt("id_employe");
                String nom = rs.getString("nom");
                String prenom = rs.getString("prenom");
                double salaire = rs.getDouble("salaire");
                LocalDate date = rs.getDate("date_embauche").toLocalDate();
                String role = rs.getString("role");
                String spec = rs.getString("specialite");

                Employe e = switch (role) {
                    case "Veterinaire" -> new Veterinaire(id, nom, prenom, salaire, date, spec);
                    case "SoignantAnimalier" -> new SoignantAnimalier(id, nom, prenom, salaire, date, spec);
                    case "Directeur" -> new Directeur(id, nom, prenom, salaire, date, spec);
                    case "Caissier" -> new Caissier(id, nom, prenom, salaire, date, spec);
                    case "ResponsableAlimentation" -> new ResponsableAlimentation(id, nom, prenom, salaire, date, spec);
                    default -> new Employe(id, nom, prenom, salaire, date);
                };
                liste.add(e);
            }
        } catch (SQLException e) { System.out.println("BD: " + e.getMessage()); }
        return liste;
    }

    public void ajouter(Employe e, String specialite) {
        String sql = "INSERT INTO employes (id_employe, nom, prenom, salaire, date_embauche, role, specialite) VALUES (?,?,?,?,?,?,?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, e.getIdEmploye());
            ps.setString(2, e.getNom());
            ps.setString(3, e.getPrenom());
            ps.setDouble(4, e.getSalaire());
            ps.setDate(5, Date.valueOf(e.getDateEmbauche()));
            ps.setString(6, e.getClass().getSimpleName());
            ps.setString(7, specialite);
            ps.executeUpdate();
        } catch (SQLException ex) { System.out.println(ex.getMessage()); }
    }

    public void modifierSalaire(int id, double nouveau) {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("UPDATE employes SET salaire = ? WHERE id_employe = ?")) {
            ps.setDouble(1, nouveau);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (SQLException e) { System.out.println(e.getMessage()); }
    }

    public void supprimer(int id) {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM employes WHERE id_employe = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { System.out.println(e.getMessage()); }
    }
}