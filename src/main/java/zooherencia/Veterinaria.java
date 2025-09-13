package zooherencia;

public class Veterinaria {
    private Consultorio consultorio;

    public Veterinaria(Consultorio consultorio) {
        this.consultorio = consultorio;
    }

    public Veterinaria() {
        this.consultorio = new Consultorio("Desconocida");
    }

    public void atender(Animal a) {
        System.out.println("Atendiendo a " + a.getNombre() + " en " + consultorio.getUbicacion());
        a.sonido(); // POLIMORFISMO: ejecuta la versión de la subclase
        // Ejemplo de downcasting seguro dentro de Veterinaria
        if (a instanceof Perro) {
            Perro p = (Perro) a;
            System.out.println("Acción específica: el perro tiene collar: " + (p.getCollar() != null ? p.getCollar() : "sin collar"));
        }
    }
}
