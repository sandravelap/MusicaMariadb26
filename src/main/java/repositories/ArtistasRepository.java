package repositories;

import DAOs.ArtistaDAO;
import database.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ArtistasRepository {
    public ArrayList<ArtistaDAO> artistasPais(String paisUser) {
        ArrayList<ArtistaDAO> artistasDAO = new ArrayList<>();
        ArtistaDAO artistaAux;
        DBConnection dbConnection = new DBConnection();
        String sql ="SElECT * from artistas where pais_origen = ?";
        try(Connection con = dbConnection.connect();
            PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, paisUser);
            ResultSet rs = pstmt.executeQuery();
            //nos devuelve un set que pasamos a List:
            while (rs.next()) {
                artistaAux = new ArtistaDAO();
                artistaAux.setNombre(rs.getString("nombre_artistico"));
                artistasDAO.add(artistaAux);
            }
        } catch (SQLException e) {
            artistasDAO=null;
        }
        return artistasDAO;
    }

    public void insertArtista(ArtistaDAO artistaDAO) throws SQLException {
        DBConnection dbConnection =  new DBConnection();
        String sql = "INSERT INTO artistas (nombre_artistico, pais_origen, genero_principal)  VALUES (?,?,?)";
        Connection miCon = dbConnection.connect();
        PreparedStatement stmt = miCon.prepareStatement(sql);
        stmt.setString(1, artistaDAO.getNombre());
        stmt.setString(2, artistaDAO.getPais());
        stmt.setString(3, artistaDAO.getGenero());
        stmt.executeUpdate();
        stmt.close();
        miCon.close();
    }
}
