package conexiones;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conectorMySQL {
    private String url = "jdbc:mysql://" + obtener("MYSQL_HOST", "127.0.0.1") +
            ":" + obtener("MYSQL_PORT", "3306") + "/instituto";
    // Credenciales por variables de entorno (Run > Edit Configurations > Environment variables).
    private String usuario = obtener("MYSQL_USER", "root");
    private String contrasena = obtener("MYSQL_PASSWORD", "root");

    private static String obtener(String variable, String porDefecto) {
        String valor = System.getenv(variable);
        return (valor == null || valor.isEmpty()) ? porDefecto : valor;
    }

    public Connection conectar() throws SQLException {
        return DriverManager.getConnection(url, usuario, contrasena);
    }
}
