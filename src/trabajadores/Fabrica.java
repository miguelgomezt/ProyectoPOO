package trabajadores;

public class Fabrica {
    private long id;
    private String pais;
    private String cuidad;
    private int capacidad;
    private String NivelAutomatizacion;

    public Fabrica() {}

    public Fabrica(long id, String cuidad, String pais,
                   int capacidad, String NivelAutomatizacion) {
        this.id = id;
        this.cuidad = cuidad;
        this.pais = pais;
        this.capacidad = capacidad;
        this.NivelAutomatizacion = NivelAutomatizacion;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getCuidad() {
        return cuidad;
    }

    public void setCuidad(String cuidad) {
        this.cuidad = cuidad;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public String getNivelAutomatizacion() {
        return NivelAutomatizacion;
    }

    public void setNivelAutomatizacion(String nivelAutomatizacion) {
        NivelAutomatizacion = nivelAutomatizacion;
    }
}
