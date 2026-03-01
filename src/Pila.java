import java.util.ArrayList;

public class Pila {
    private ArrayList<Nodo> rutinas;

    // Constructor
    public Pila() {
        rutinas =  new ArrayList<>();
    }

    //Metodos
    public boolean estaVacia() {
        return rutinas.isEmpty();
    }

    public void push(String nombreRutina, String tipoRetorno) {
        Nodo nuevoNodo = new Nodo(nombreRutina, tipoRetorno);
        rutinas.add(nuevoNodo);
    }

    public void pop() {
        if (estaVacia()) {
            System.out.println("La pila está vacía. No hay rutinas a retornar.");
        } else {
            System.out.println("Retornando de la rutina: " + rutinas.getLast().getNombreRutina());
            rutinas.removeLast();
        }
    }

    public void peek() {
        if (estaVacia()) {
            System.out.println("La pila está vacía.");
        } else {
            System.out.println("Rutina que se ejecuta primero: " + rutinas.getLast().getNombreRutina() + " de tipo " + rutinas.getLast().getTipoRetorno());
        }
    }
}