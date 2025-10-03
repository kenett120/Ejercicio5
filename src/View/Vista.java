package View;

import Model.Proceso;
import java.util.List;
import java.util.Scanner;

/**
 * Nombre: Kenett Ortega
 * Carnet: 25777
 * Curso: CC2008 - Programación Orientada a Objetos
 * Clase: Vista
 * Descripción: Gestiona la interacción con el usuario. Muestra mensajes,
 *              recibe entradas y muestra la lista de procesos.
 */
public class Vista {
    private Scanner sc = new Scanner(System.in);

    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }

    public void mostrarProcesos(List<Proceso> lista) {
        System.out.println("----- Lista de Procesos -----");
        for (Proceso p : lista) {
            System.out.println(p);
        }
        System.out.println("-----------------------------");
    }

    public int leerEntero() {
        return sc.nextInt();
    }

    public String leerTexto() {
        sc.nextLine(); // limpiar buffer
        return sc.nextLine();
    }

    public int leerOpcion() {
        System.out.print("Seleccione una opción: ");
        return sc.nextInt();
    }
}

