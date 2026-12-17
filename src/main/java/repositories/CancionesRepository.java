package repositories;

import database.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CancionesRepository {

    public boolean borrarCancion(String nombreCancion) throws SQLException {
        boolean cancionOK = true;
        DBConnection dbConnection =  new DBConnection();
        String sql = "DELETE FROM canciones WHERE titulo like ?";
        Connection miCon = dbConnection.connect();
        PreparedStatement stmt = miCon.prepareStatement(sql);
        stmt.setString(1, nombreCancion);
        if (stmt.executeUpdate()==0){
            cancionOK = false;
        }
        miCon.close();
        return cancionOK;
    }
}
