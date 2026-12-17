package services;

import DAOs.ArtistaDAO;
import DTOs.ArtistaDTO;
import repositories.ArtistasRepository;

import java.sql.SQLException;
import java.util.ArrayList;

public class ArtistasServices {
    public ArrayList<String> artistasPais(String paisUser) {
        ArtistasRepository artistasRepository = new ArtistasRepository();
        ArrayList<String> artistas = new ArrayList<>();
        ArrayList<ArtistaDAO> artistasDAO = artistasRepository.artistasPais(paisUser);
        //ahora hay que mapear de DAO a DTO, que en este caso solo es un arraylist de strings
        for (ArtistaDAO art : artistasDAO){
            artistas.add(art.getNombre());
        }
        return artistas;
    }

    public String insertArtista(ArtistaDTO nuevoArtista) {
        String mensaje="";
        ArtistaDAO artistaDAO = new ArtistaDAO();
        artistaDAO.setNombre(nuevoArtista.getNombre());
        artistaDAO.setPais(nuevoArtista.getPais());
        artistaDAO.setGenero(nuevoArtista.getGenero());
        ArtistasRepository artistasRepository =  new ArtistasRepository();
        try {
            artistasRepository.insertArtista(artistaDAO);
            mensaje = "Artista insertado correctamente. ";
        } catch (SQLException e) {
            mensaje = "Algo fue mal. ";
        }
        return mensaje;
    }
}
