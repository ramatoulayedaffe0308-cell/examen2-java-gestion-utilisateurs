package Models;

public class Role {

    private int idRole;
    private String libelle;

    public Role() {
    }

    public Role(int idRole, String libelle) {
        this.idRole = idRole;
        this.libelle = libelle;
    }

    public int getIdRole() {
        return idRole;
    }
    public String getLibelle() {
        return libelle;
    }

    public void setIdRole(int idRole) {
        this.idRole = idRole;
    }
    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    @Override
    public String toString() {
        return "Role{" +
                "idRole=" + idRole +
                ", libelle='" + libelle + '\'' +
                '}';
    }
}
