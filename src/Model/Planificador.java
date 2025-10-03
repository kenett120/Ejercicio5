package Model;

import java.util.ArrayList;
import java.util.List;

/**
 * Nombre: Kenett Ortega
 * Carnet: 25777
 * Curso: CC2008 - Programación Orientada a Objetos
 * Clase: Planificador
 * Descripción: Gestiona una lista de procesos y permite ejecutarlos de manera polimórfica.
 */
public class Planificador {
    private List<Proceso> procesos;
    private int contadorPID;

    public Planificador() {
        procesos = new ArrayList<>();
        contadorPID = 1;
    }

    public void agregarProceso(Proceso proceso) {
        procesos.add(proceso);
    }

    public boolean eliminarProceso(int pid) {
        return procesos.removeIf(p -> p.getPid() == pid);
    }

    public void ejecutarTodos() {
        for (Proceso p : procesos) {
            p.ejecutar();
        }
    }

    public Proceso buscarProceso(int pid) {
        for (Proceso p : procesos) {
            if (p.getPid() == pid) return p;
        }
        return null;
    }

    public List<Proceso> obtenerProcesos() {
        return procesos;
    }

    public int generarPID() {
        return contadorPID++;
    }

    public int cantidadProcesos() {
        return procesos.size();
    }
}

