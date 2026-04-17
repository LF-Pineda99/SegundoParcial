import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ListaDobleCircular lista = new ListaDobleCircular();
        Scanner sc = new Scanner(System.in);
        int opcion, dato;

        do {
            System.out.println("\n--- MENÚ LISTA DOBLE CIRCULAR ---");
            System.out.println("1. Insertar al inicio\n2. Insertar al final\n3. Eliminar al inicio");
            System.out.println("4. Eliminar al final\n5. Buscar elemento\n6. Imprimir lista\n7. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Dato: ");
                    lista.insertarInicio(sc.nextInt());
                    lista.imprimir();
                    break;
                case 2:
                    System.out.print("Dato: ");
                    lista.insertarFinal(sc.nextInt());
                    lista.imprimir();
                    break;
                case 3:
                    lista.eliminarInicio();
                    lista.imprimir();
                    break;
                case 4:
                    lista.eliminarFinal();
                    lista.imprimir();
                    break;
                case 5:
                    System.out.print("Buscar: ");
                    lista.buscar(sc.nextInt());
                    break;
                case 6:
                    lista.imprimir();
                    break;
            }
        } while (opcion != 7);
    }
}