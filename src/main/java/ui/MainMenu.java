package ui;

import DTOs.ArtistaDTO;
import myLib.UserMethods;
import services.ArtistasServices;
import services.CancionesServices;

import java.util.ArrayList;
import java.util.Scanner;


public class MainMenu {
    private Scanner scanner = new Scanner(System.in);
    private boolean exitMenu = false;


    public void showMenu(){
        UserMethods userMethods = new UserMethods();
        do{
            userMethods.myPrinter("Elige una opción: ");
            userMethods.myPrinter("1. Lista de artistas de un país.");
            userMethods.myPrinter("2. Insertar artista.");
            userMethods.myPrinter("3. Borrar canción.");
            userMethods.myPrinter("4. Leer json e insertar artistas.");
            userMethods.myPrinter("0. Exit.");
            processOption(requestOption());
        }while(!exitMenu);
    }
    private String requestOption(){
        return this.scanner.nextLine();
    }

    private void processOption(String option){
        UserMethods userMethods = new UserMethods();
        ArtistasServices artistasServices = new ArtistasServices();
        CancionesServices cancionesServices = new CancionesServices();
        switch(option){
            case "0" -> exitMenu = true;
            case "1" -> {
                String paisUser = userMethods.requestString("Introduce el país: ");
                ArrayList<String> artistas = artistasServices.artistasPais(paisUser);
                for (String nombreArtista : artistas){
                    userMethods.myPrinter(nombreArtista);
                }
            }
            case "2" -> {
                ArtistaDTO nuevoArtista = new ArtistaDTO();
                nuevoArtista.setNombre(userMethods.requestString("Introduce el nombre del artista: "));
                nuevoArtista.setPais(userMethods.requestString("Introduce el nombre de su país de origen: "));
                nuevoArtista.setGenero(userMethods.requestString("Introduce su género musical principal: "));
                userMethods.myPrinter(artistasServices.insertArtista(nuevoArtista));
            }
            case "3" -> {
                String nombreCancion = userMethods.requestString("Introduce el nombre de la canción a borrar: ");
                userMethods.myPrinter(cancionesServices.borrarCancion(nombreCancion));
            }
            case "4" -> {
                userMethods.myPrinter("Todavía no implementada.");
            }
            default -> userMethods.myPrinter("Wrong option.");
        }
    }
}
