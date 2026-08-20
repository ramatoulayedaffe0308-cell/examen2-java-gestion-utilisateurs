package DAO;
import Models.Role;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RoleDAO {

    private Connection connection;
    public RoleDAO() {
        connection = DAO.Connection.getConnection();
    }

    //ajout role
    public void ajouterRole (Role role) {
        String sql = "INSERT INTO role(libelle) VALUES (?)";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, role.getLibelle());
            ps.executeUpdate();
            System.out.println("Role ajoute avec succes");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //supprimer role
    public void supprimerRole(int idRole) {
        String sql = "DELETE FROM role WHERE idRole = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, idRole);
            ps.executeUpdate();

            System.out.println("Role supprime avec succes.");

        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    //affichage roles disponibles
    public void afficherRoles() {
        String sql = "SELECT * FROM role";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== ROLES DISPONIBLES =====");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("idRole") + " - " +
                                rs.getString("libelle")
                );
            }

        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

}
