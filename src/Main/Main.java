package Main;

import Controller.Controlador;

/**
 * Nombre: Kenett Ortega
 * Carnet: 25777
 * Curso: CC2008 - Programación Orientada a Objetos
 * Clase: Principal
 * Descripción: Clase principal que inicia la aplicación creando el
 *              controlador y llamando a iniciar().
 */
public class Main {
    public static void main(String[] args) {
        Controlador controlador = new Controlador();
        controlador.iniciar();
    }
}
