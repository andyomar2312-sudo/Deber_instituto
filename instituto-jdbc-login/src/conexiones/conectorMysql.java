package conexiones;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class conectorMysql {
    private String url = "jdbc:mysql://127.0.0.1:3306/instituto";
    private String usuario = "root";
    private String contrasena = "root";
    public Connection conectar() throws SQLException {
        return DriverManager.getConnection(url, usuario, contrasena);
    }
}
