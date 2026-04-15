import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc   = new Scanner(System.in);
        ListaDobleCircular lista = new ListaDobleCircular();
        int opcion;

        do {
            mostrarMenu();
            System.out.print("  Seleccione una opción: ");
            opcion = sc.nextInt();
            System.out.println();

            switch (opcion) {

                case 1:
                    System.out.print("  Ingrese el valor a insertar al inicio: ");
                    lista.insertarInicio(sc.nextInt());
                    System.out.println("  ✔ Elemento insertado al inicio.");
                    lista.imprimir();
                    break;

                case 2:
                    System.out.print("  Ingrese el valor a insertar al final: ");
                    lista.insertarFinal(sc.nextInt());
                    System.out.println("  ✔ Elemento insertado al final.");
                    lista.imprimir();
                    break;

                case 3:
                    lista.eliminarInicio();
                    System.out.println("  ✔ Elemento eliminado del inicio.");
                    lista.imprimir();
                    break;

                case 4:
                    lista.eliminarFinal();
                    System.out.println("  ✔ Elemento eliminado del final.");
                    lista.imprimir();
                    break;

                case 5:
                    System.out.print("  Ingrese el valor a buscar: ");
                    int valor = sc.nextInt();
                    if (lista.buscar(valor)) {
                        System.out.println("  ✔ El elemento " + valor + " SÍ está en la lista.");
                    } else {
                        System.out.println("  ✘ El elemento " + valor + " NO está en la lista.");
                    }
                    break;

                case 6:
                    lista.imprimir();
                    break;

                case 7:
                    System.out.println("  Saliendo del programa. ¡Hasta luego!");
                    break;

                default:
                    System.out.println("  [!] Opción inválida. Intente de nuevo.");
            }

            System.out.println();

        } while (opcion != 7);

        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("========================================");
        System.out.println("   LISTA DOBLEMENTE ENLAZADA CIRCULAR  ");
        System.out.println("========================================");
        System.out.println("  1. Insertar al inicio");
        System.out.println("  2. Insertar al final");
        System.out.println("  3. Eliminar al inicio");
        System.out.println("  4. Eliminar al final");
        System.out.println("  5. Buscar elemento");
        System.out.println("  6. Imprimir lista");
        System.out.println("  7. Salir");
        System.out.println("========================================");
    }
}