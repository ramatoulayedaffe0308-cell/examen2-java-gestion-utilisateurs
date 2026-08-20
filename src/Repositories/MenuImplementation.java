package Repositories;

import DAO.RoleDAO;
import DAO.UtilisateurDAO;
import Models.Role;
import Models.Utilisateur;
import java.util.Scanner;

public class MenuImplementation implements Interface {

    private UtilisateurDAO utilisateurDAO;
    private RoleDAO roleDAO;
    private Scanner sc;

    public MenuImplementation() {
        utilisateurDAO = new UtilisateurDAO();
        roleDAO = new RoleDAO();
        sc = new Scanner(System.in);
    }


    @Override
    public void ajoutRole(Role r) {
        System.out.print("Libelle (ADMIN / USER) : ");
        String libelle = sc.nextLine();

        r.setLibelle(libelle);

        roleDAO.ajouterRole(r);
    }

    @Override
    public void ajoutUtilisateur(Utilisateur u) {
        System.out.print("Nom complet : ");
        String nom = sc.nextLine();

        System.out.print("Email : ");
        String email = sc.nextLine();

        System.out.print("Age : ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Telephone : ");
        int telephone = sc.nextInt();
        sc.nextLine();

        roleDAO.afficherRoles();
        System.out.print("Choisissez le role : ");
        int idRole = sc.nextInt();

        Utilisateur utilisateur = new Utilisateur();

        utilisateur.setNomComplet(nom);
        utilisateur.setEmail(email);
        utilisateur.setAge(age);
        utilisateur.setTelephone(telephone);
        utilisateur.setIdRole(idRole);

        utilisateurDAO.ajouterUtilisateur(utilisateur);
    }

    @Override
    public void supprimerRole() {
        System.out.print("Id role : ");
        int id = sc.nextInt();

        roleDAO.supprimerRole(id);
    }

    @Override
    public double AfficherMoyenAge() {
        double moyenne = utilisateurDAO.moyenneAge();
        System.out.println("La moyenne d'age est : " + moyenne);

        return moyenne;
    }

    @Override
    public void afficherPlusAge() {
        Utilisateur utilisateur = utilisateurDAO.utilisateurPlusAge();

        if (utilisateur != null) {
            System.out.println("ID : " + utilisateur.getIdUtilisateur());
            System.out.println("Nom : " + utilisateur.getNomComplet());
            System.out.println("Email : " + utilisateur.getEmail());
            System.out.println("Age : " + utilisateur.getAge());
            System.out.println("Telephone : " + utilisateur.getTelephone());
            System.out.println("ID Role : " + utilisateur.getIdRole());

        } else {
            System.out.println("Aucun utilisateur trouvé.");
        }
    }

    @Override
    public void afficherRoleUtilisateur() {
        sc.nextLine();
        System.out.print("Role (ADMIN/USER) : ");
        String role = sc.nextLine();

        utilisateurDAO.afficherUtilisateursParRole(role);
    }


}


