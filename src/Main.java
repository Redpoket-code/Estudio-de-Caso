import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        Pila pilaRutinas = new Pila();
        BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
        boolean salir = false;

        while (!salir) {
            try {
                System.out.println("\n*** Menú de Opciones ***");
                System.out.println("1. Llamar a una rutina");
                System.out.println("2. Retornar de la rutina actual");
                System.out.println("3. Ver la rutina en el tope de la pila");
                System.out.println("4. Salir");
                System.out.print("Seleccione una opción: ");

                int opcion = Integer.parseInt(entrada.readLine());

                switch (opcion) {
                    case 1:
                        System.out.print("Ingrese el nombre de la rutina: ");
                        String nombreRutina = entrada.readLine();
                        System.out.print("Ingrese el tipo de retorno (ejemplo: void, int, String): ");
                        String tipoRetorno = entrada.readLine();
                        pilaRutinas.push(nombreRutina, tipoRetorno);
                        System.out.println("Rutina " + nombreRutina + " de tipo " + tipoRetorno + " llamada y apilada.");
                        break;
                    case 2:
                        pilaRutinas.pop();
                        break;
                    case 3:
                        pilaRutinas.peek();
                        break;
                    case 4:
                        salir = true;
                        System.out.println("Saliendo del programa...");
                        break;
                    default:
                        System.out.println("Opción no válida. Por favor, seleccione una opción válida.");
                        break;
                }
            } catch (IOException e) {
                System.out.println("Error al leer la entrada: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un número válido para la opción.");
            }
        }
    }
}