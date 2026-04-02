import java.sql.Connection;
import java.sql.DriverManager;
public class Conexion {
     public static void main(String[] args) {
        conectar();
    }
    public static Connection conectar(){
        Connection conn = null;
        try{
            String url = "jdbc:mysql://localhost:3306/login_java";
            String user = "root";
            String password = "";
            
            conn = DriverManager.getConnection(url,user,password);
            System.out.println("Conexion Exitosa..!!");
        }catch(Exception e){
            System.out.println("Error: " +e.getMessage());
        }
        return conn;
    }
    
}
