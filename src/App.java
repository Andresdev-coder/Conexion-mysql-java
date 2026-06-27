import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;


public class App {
    public static void main(String[] args) {
        String db = "conexion_mysql";
        String user = "root";
        String password = "root11a";
        String url = "jdbc:mysql://localhost:3306/" + db;
        Connection conexion;
        Statement statement;
        ResultSet rs;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            Logger.getLogger(App.class.getName()).log(Level.SEVERE, null, e);
            return;
        }

        // Crear conexion
        try {
            conexion = DriverManager.getConnection(url, user, password);
            statement = conexion.createStatement();
            statement.executeUpdate("INSERT INTO usuarios(nombre, contrasena) VALUES('Javier', '12345')");
            rs = statement.executeQuery("SELECT * FROM usuarios");
            rs.next();
            do {
                System.out.println(rs.getInt("id")+" : "+rs.getString("nombre"));
            } while(rs.next());
        } catch (Exception e) {
            Logger.getLogger(App.class.getName()).log(Level.SEVERE, "Error en la base de datos", e);
        }
    }
}
