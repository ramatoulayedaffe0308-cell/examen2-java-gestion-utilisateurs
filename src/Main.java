
import Models.Role;
import Models.Utilisateur;
import Repositories.MenuImplementation;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        MenuImplementation menu = new MenuImplementation();
        Scanner sc = new Scanner(System.in);

        int choix;
        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Ajouter un role");
            System.out.println("2. Ajouter un utilisateur");
            System.out.println("3. Supprimer un role");
            System.out.println("4. Afficher la moyenne d'age");
            System.out.println("5. Afficher l'utilisateur le plus age");
            System.out.println("6. Afficher les utilisateurs role");
            System.out.println("7. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();


            switch (choix) {
                case 1:
                    Role role = new Role();
                    menu.ajoutRole(role);
                    break;

                case 2:
                    Utilisateur utilisateur = new Utilisateur();
                    menu.ajoutUtilisateur(utilisateur);
                    break;

                case 3:
                    menu.supprimerRole();
                    break;

                case 4:
                    menu.AfficherMoyenAge();
                    break;

                case 5:
                    menu.afficherPlusAge();
                    break;

                case 6:
                    menu.afficherRoleUtilisateur();
                    break;

                case 7:
                    System.out.println("Fin du programme");
                    break;

                default:
                    System.out.println("Choix invalide");
            }
        } while(choix != 7);
        sc.close();
    }
}

