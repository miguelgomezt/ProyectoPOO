package trabajadores;

public class RegistroEsclavos {
    private String ultimoAcceso;
    private String nivelCifrado;

    public RegistroEsclavos() {}
    public RegistroEsclavos(String ultimoAcceso, String nivelCifrado) {
        this.ultimoAcceso = ultimoAcceso;
        this.nivelCifrado = nivelCifrado;
    }

    public String getUltimoAcceso() {
        return ultimoAcceso;
    }

    public void setUltimoAcceso(String ultimoAcceso) {
        this.ultimoAcceso = ultimoAcceso;
    }

    public String getNivelCifrado() {
        return nivelCifrado;
    }

    public void setNivelCifrado(String nivelCifrado) {
        this.nivelCifrado = nivelCifrado;
    }
}
