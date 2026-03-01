public class Nodo {
    private String nombreRutina;
    private String tipoRetorno;

    // Constructor
    public Nodo(String nombreRutina, String tipoRetorno) {
        this.nombreRutina = nombreRutina;
        this.tipoRetorno = tipoRetorno;
    }

    public String getNombreRutina() {
        return nombreRutina;
    }

    public String getTipoRetorno() {
        return tipoRetorno;
    }

    public void setNombreRutina(String nombreRutina) {
        this.nombreRutina = nombreRutina;
    }

    public void setTipoRetorno(String tipoRetorno) {
        this.tipoRetorno = tipoRetorno;
    }

    @Override
    public String toString() {
        return "Nodo{" +
                "nombreRutina='" + nombreRutina + '\n' +
                ", tipoRetorno='" + tipoRetorno + '\n' +
                "}";
    }
}
