package Repositories;
import Models.Role;
import Models.Utilisateur;

public interface Interface {
    void ajoutRole(Role r);
    void ajoutUtilisateur(Utilisateur u);
    void supprimerRole();
    double AfficherMoyenAge();
    void afficherPlusAge();
    void afficherRoleUtilisateur();

}
