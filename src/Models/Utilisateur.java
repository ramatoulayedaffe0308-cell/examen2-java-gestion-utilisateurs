package Models;

public class Utilisateur {

     private int idUtilisateur;
     private String nomComplet;
     private String email;
     private int age;
     private int telephone;
     private int idRole;

    public Utilisateur() {
    }
    public Utilisateur(int idUtilisateur, String nomComplet, String email, int age, int telephone, int idRole) {
        this.idUtilisateur = idUtilisateur;
        this.nomComplet = nomComplet;
        this.email = email;
        this.age = age;
        this.telephone = telephone;
        this.idRole = idRole;
    }

    public int getIdUtilisateur() {
        return idUtilisateur;
    }
    public String getNomComplet() {
        return nomComplet;
    }
    public String getEmail() {
        return email;
    }
    public int getAge() {
        return age;
    }
    public int getTelephone() {
        return telephone;
    }
    public int getIdRole() {
        return idRole;
    }

    public void setIdUtilisateur(int idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }
    public void setNomComplet(String nomComplet) {
        this.nomComplet = nomComplet;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void setTelephone(int telephone) {
        this.telephone = telephone;
    }
    public void setIdRole(int idRole) {
        this.idRole = idRole;
    }

    @Override
    public String toString() {
        return "Utilisateur{" +
                "idUtilisateur=" + idUtilisateur +
                ", nomComplet='" + nomComplet + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                ", telephone=" + telephone +
                ", idRole=" + idRole +
                '}';
    }
}
