package zooherencia;

public class Consultorio {
    private String ubicacion;

    public Consultorio(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    @Override
    public String toString() {
        return "Consultorio(ubicación=" + ubicacion + ")";
    }
}
