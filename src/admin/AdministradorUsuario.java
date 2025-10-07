package admin;

public class AdministradorUsuario {
    private String nivelAcceso;

    public AdministradorUsuario(){
    }
    public AdministradorUsuario(String nivelAcceso) {
        this.nivelAcceso = nivelAcceso;
    }

    public String getNivelAcceso() {
        return nivelAcceso;
    }

    public void setNivelAcceso(String nivelAcceso) {
        this.nivelAcceso = nivelAcceso;
    }
}
