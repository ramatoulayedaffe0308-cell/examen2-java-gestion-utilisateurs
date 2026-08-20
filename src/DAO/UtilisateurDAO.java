package DAO;
import Models.Utilisateur;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UtilisateurDAO {

    private Connection connection;
    public UtilisateurDAO() {
        connection = DAO.Connection.getConnection();
    }


    //ajout utilisateur
    public void ajouterUtilisateur(Utilisateur utilisateur) {
        String sql = "INSERT INTO utilisateur(nomComplet, email, age, telephone, idRole)" + " VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, utilisateur.getNomComplet());
            ps.setString(2, utilisateur.getEmail());
            ps.setInt(3, utilisateur.getAge());
            ps.setInt(4, utilisateur.getTelephone());
            ps.setInt(5, utilisateur.getIdRole());
            ps.executeUpdate();
            System.out.println("Ajout réussi");

        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());

        }
    }


    //moyenne d'age
    public double moyenneAge() {
        String sql = "SELECT AVG(age) FROM Utilisateur";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }


    // utilisateur plus age
    public Utilisateur utilisateurPlusAge() {
        String sql = "SELECT * FROM Utilisateur " +
                "WHERE age = (SELECT MAX(age) FROM Utilisateur)";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Utilisateur u = new Utilisateur();
                u.setIdUtilisateur(rs.getInt("idUtilisateur"));
                u.setNomComplet(rs.getString("nomComplet"));
                u.setEmail(rs.getString("email"));
                u.setAge(rs.getInt("age"));
                u.setTelephone(rs.getInt("telephone"));
                u.setIdRole(rs.getInt("idRole"));

                return u;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }


    // role utilisateur saisie
    public void afficherUtilisateursParRole(String role) {
        String sql = "SELECT u.* " +
                "FROM Utilisateur u " +
                "JOIN Role r ON u.idRole = r.idRole " +
                "WHERE r.libelle = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, role);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("ID : " + rs.getInt("idUtilisateur"));
                System.out.println("Nom : " + rs.getString("nomComplet"));
                System.out.println("Email : " + rs.getString("email"));
                System.out.println("Age : " + rs.getInt("age"));
                System.out.println("-------------------");
            }

        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}