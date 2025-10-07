package admin;

public class AdministradorContenido {
    private String perimisoEdicion;

    public AdministradorContenido(){
    }
    public AdministradorContenido(String perimisoEdicion){
        this.perimisoEdicion = perimisoEdicion;
    }

    public String getPerimisoEdicion() {
        return perimisoEdicion;
    }

    public void setPerimisoEdicion(String perimisoEdicion) {
        this.perimisoEdicion = perimisoEdicion;
    }
}
