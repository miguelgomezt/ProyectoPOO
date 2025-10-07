package users;
import java.util.Date;

public class Duena {
    private int claveMaestra;
    private Date fechaCoronacion;

    public Duena(){}
    public Duena(int claveMaestra, Date fechaCoronacion) {
        this.claveMaestra = claveMaestra;
        this.fechaCoronacion = fechaCoronacion;
    }

    public int getClaveMaestra() {
        return claveMaestra;
    }

    public void setClaveMaestra(int claveMaestra) {
        this.claveMaestra = claveMaestra;
    }

    public Date getFechaCoronacion() {
        return fechaCoronacion;
    }

    public void setFechaCoronacion(Date fechaCoronacion) {
        this.fechaCoronacion = fechaCoronacion;
    }
}
