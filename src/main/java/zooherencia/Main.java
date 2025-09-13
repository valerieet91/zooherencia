package zooherencia;

public class Main {
    public static void main(String[] args) {
        Veterinaria vet = new Veterinaria(new Consultorio("Centro Vet"));

        Perro perro = new Perro("Firu", new Collar("rojo"));
        Gato gato = new Gato("Misu");

        // Polimorfismo: aunque atender recibe Animal, se ejecuta el sonido específico
        vet.atender(perro); // Perro -> Guau
        vet.atender(gato);  // Gato -> Miau

        // Upcasting: tratamos un Perro como Animal
        Animal a = new Perro("Rocky", new Collar("azul"));

        // instanceof + downcasting para usar métodos específicos de Perro
        if (a instanceof Perro) {
            Perro p = (Perro) a; // downcast seguro
            p.saludar(); // método propio de Perro
        }

        // Genéricos: caja que guarda un Animal
        Caja<Animal> caja = new Caja<>();
        caja.set(gato); // guardamos un Gato (subclase de Animal)
        Animal guardado = caja.get();
        vet.atender(guardado);
    }
}
