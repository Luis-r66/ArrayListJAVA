package Ejercicio2;

import java.util.ArrayList;

public class EjercicioDos {
    public static void main(String[] args) {
        ArrayList<String> nombres = new ArrayList<>();
        
        nombres.add("Luis");
        nombres.add("Ana");
        nombres.add("Carlos");
        nombres.add("Maria");
        nombres.add("Pedro");

        System.out.println("Nombres iniciales:");
        for (int i = 0; i < nombres.size(); i++) {
            System.out.println("Posición " + i + ": " + nombres.get(i));
        }

        nombres.add("Juan"); // al final
        nombres.add(0, "Sofia"); // en la posición 0
        System.out.println("\nDespués de añadir 2 nombres: " + nombres);

        nombres.remove(3); // posición 3
        nombres.remove(nombres.size() - 1); // última posición
        System.out.println("\nDespués de borrar: " + nombres);

        nombres.add("Luis");
        System.out.println("\nDespués de añadir repetido: " + nombres);

        // e) Retirar un elemento que no existe
        boolean eliminado = nombres.remove("Andres");
        System.out.println("\nIntentar borrar 'Andres': " + eliminado);


        nombres.remove("Luis");
        System.out.println("\nDespués de eliminar un 'Luis': " + nombres);

        nombres.clear();
        System.out.println("\nLista vacía? " + nombres.isEmpty());

        // h) Retirar de lista vacía
        if (!nombres.isEmpty()) {
            nombres.remove(0);
        } else {
            System.out.println("\nNo se puede borrar, la lista está vacía.");
        }


        try {
            nombres.add(3, "ultimojuan");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("\nError: no se puede insertar en posición 3 si la lista está vacía.");
        }
    }
}
