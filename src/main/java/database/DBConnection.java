package database;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    //no se necesita la conexión al SGBD porque la URL es la misma para crear la base de datos
    //si el archivo no existe, lo crea.
    private static final String URL_BD = "jdbc:mariadb://localhost:3006/streaming_musical";
    private static final String USER = "root";
    private static final String PASSWORD = "admin";
    public Connection connect() throws SQLException {

        Connection connection  = DriverManager.getConnection(URL_BD, USER, PASSWORD);

        return connection;
    }

}
