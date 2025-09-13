package zooherencia;

public class Gato extends Animal {
    public Gato(String nombre) {
        super(nombre);
    }

    @Override
    public void sonido() {
        System.out.println(nombre + " dice: ¡Miau!");
    }

    // Método específico de Gato
    public void ronronear() {
        System.out.println(nombre + " está ronroneando.");
    }
}
