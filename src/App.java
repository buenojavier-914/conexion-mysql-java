import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class App {
    public static void main(String[] args) {
        String db = "filtramas";
        String user = "root";
        String password = "Javier1914.";
        String url = "jdbc:mysql://localhost:3306/" + db;
        Connection conexion;
        Statement statement;
        ResultSet rs;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            Logger.getLogger(App.class.getName()).log(Level.SEVERE, "Error al conectar el Driver", e);
            return;
        }

        // Crear conexion
        try {
            conexion = DriverManager.getConnection(url, user, password);
            statement = conexion.createStatement();
            
            // Corrección 1: Se agrega 'apellido' (obligatorio) y se usa CLIENTE en mayúsculas
            statement.executeUpdate("INSERT INTO CLIENTE(nombre, apellido, correo) VALUES('JavierPrube', 'Perez', 'correoPrueba')");
            
            // Corrección 2: Consulta a la tabla en mayúsculas
            rs = statement.executeQuery("SELECT * FROM CLIENTE");
            
            // Corrección 3: Uso de 'while' estándar e 'id_cliente' en lugar de 'id'
            while (rs.next()) {
                System.out.println(rs.getInt("id_cliente") + " : " + rs.getString("nombre"));
            }
            
            // Buena práctica: Cerrar los recursos abiertos
            rs.close();
            statement.close();
            conexion.close();

        } catch (Exception e) {
            Logger.getLogger(App.class.getName()).log(Level.SEVERE, "Error en la base de datos", e);
        }
    }
}