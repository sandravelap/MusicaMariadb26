package services;

import repositories.CancionesRepository;

import java.sql.SQLException;

public class CancionesServices {
    public String borrarCancion(String nombreCancion) {
        CancionesRepository cancionesRepository = new CancionesRepository();
        String mensaje ="";
        try {
            if (cancionesRepository.borrarCancion(nombreCancion)){
                mensaje = "Canción borrada correctamente.";
            }else{
                mensaje ="No se encontró esa canción.";
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return mensaje;
    }
}
