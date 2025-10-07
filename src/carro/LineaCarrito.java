package carro;

public class LineaCarrito {
    private int cantidad;
    private float subtotal;

    public LineaCarrito(){}
    public LineaCarrito(int cantidad, float subtotal) {
        this.cantidad = cantidad;
        this.subtotal = subtotal;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public float getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(float subtotal) {
        this.subtotal = subtotal;
    }
}
