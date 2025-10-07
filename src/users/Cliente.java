package users;

import java.util.Date;

public class Cliente {
    private String Direccion;
    private int telefono;
    private String metodoPago;

    public Cliente() {
    }

    public Cliente(String direccion, int telefono, String metodoPago) {
        Direccion = direccion;
        this.telefono = telefono;
        this.metodoPago = metodoPago;
    }

    public String getDireccion() {
        return Direccion;
    }

    public void setDireccion(String direccion) {
        Direccion = direccion;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }
}