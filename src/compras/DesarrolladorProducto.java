package compras;

public class DesarrolladorProducto {
    private String especialidad;

    public DesarrolladorProducto(){}

    public DesarrolladorProducto(String especialidad){
        this.especialidad = especialidad;
    }
    public String getEspecialidad() {
        return especialidad;
    }
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}
