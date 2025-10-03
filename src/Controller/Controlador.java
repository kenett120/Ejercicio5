package Controller;

import Model.*;
import View.Vista;

/**
 * Nombre: Kenett Ortega
 * Carnet: 25777
 * Curso: CC2008 - Programación Orientada a Objetos
 * Clase: Controlador
 * Descripción: Coordina el modelo y la vista, implementando la lógica del
 *              simulador de procesos.
 */
public class Controlador {
    private Planificador planificador;
    private Vista vista;

    public Controlador() {
        vista = new Vista();
        planificador = new Planificador();
    }

    public void iniciar() {
        int opcion = 0;
        do {
            vista.mostrarMensaje("1. Crear Proceso\n2. Listar Procesos\n3. Ejecutar Todos\n4. Eliminar Proceso\n0. Salir");
            opcion = vista.leerOpcion();
            switch(opcion) {
                case 1: crearProceso(); break;
                case 2: listarProcesos(); break;
                case 3: ejecutarProcesos(); break;
                case 4: eliminarProceso(); break;
                case 0: vista.mostrarMensaje("Saliendo..."); break;
                default: vista.mostrarMensaje("Opción inválida"); break;
            }
        } while(opcion != 0);
    }

    public void crearProceso() {
        vista.mostrarMensaje("Tipo de proceso: 1-CPU, 2-I/O, 3-Daemon");
        int tipo = vista.leerOpcion();
        vista.mostrarMensaje("Nombre del proceso:");
        String nombre = vista.leerTexto();
        int pid = planificador.generarPID();
        switch(tipo) {
            case 1: planificador.agregarProceso(new ProcesoCPU(pid, nombre)); break;
            case 2: planificador.agregarProceso(new ProcesoIO(pid, nombre)); break;
            case 3: planificador.agregarProceso(new Daemon(pid, nombre)); break;
            default: vista.mostrarMensaje("Tipo inválido"); return;
        }
        vista.mostrarMensaje("Proceso creado con PID " + pid);
    }

    public void listarProcesos() {
        vista.mostrarProcesos(planificador.obtenerProcesos());
    }

    public void ejecutarProcesos() {
        planificador.ejecutarTodos();
    }

    public void eliminarProceso() {
        vista.mostrarMensaje("Ingrese PID del proceso a eliminar:");
        int pid = vista.leerEntero();
        if(planificador.eliminarProceso(pid)) {
            vista.mostrarMensaje("Proceso eliminado");
        } else {
            vista.mostrarMensaje("PID no encontrado");
        }
    }
}

