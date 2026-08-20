package DAO;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connection {

    public static java.sql.Connection getConnection() {
        String URL ="jdbc:mysql://localhost:3306/examen2_java";
        String Username="root";
        String password="";
        java.sql.Connection connect=null;
        try{
            connect= DriverManager.getConnection(URL,Username,password);

        }catch (SQLException e){
            //System.out.println("Erreur de connexion :");
            e.printStackTrace();
        }
        return connect;
    }

}
