package zooherencia;

public class Perro extends Animal {
    private Collar collar;

    public Perro(String nombre, Collar collar) {
        super(nombre); // llama al constructor de Animal
        this.collar = collar;
    }

    @Override
    public void sonido() {
        System.out.println(nombre + " dice: ¡Guau! (collar: " + (collar != null ? collar.getColor() : "sin collar") + ")");
    }

    // Método específico de Perro
    public void saludar() {
        System.out.println(nombre + " mueve la cola y saluda.");
    }

    public Collar getCollar() { return collar; }
    public void setCollar(Collar collar) { this.collar = collar; }
}
