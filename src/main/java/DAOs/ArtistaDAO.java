package DAOs;

public class ArtistaDAO {
    private Integer id;
    private String nombre;
    private String pais;
    private String genero;
    private Integer numOyentes;
    private boolean verificado;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Integer getNumOyentes() {
        return numOyentes;
    }

    public void setNumOyentes(Integer numOyentes) {
        this.numOyentes = numOyentes;
    }

    public boolean isVerificado() {
        return verificado;
    }

    public void setVerificado(boolean verificado) {
        this.verificado = verificado;
    }
}
