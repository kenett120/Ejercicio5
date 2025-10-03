package Model;

/**
 * Nombre: Kenett Ortega
 * Carnet: 25777
 * Curso: CC2008 - Programación Orientada a Objetos
 * Clase: ProcesoCPU
 * Descripción: Representa procesos intensivos en CPU. Hereda de Proceso y permite
 *              ejecutar tareas polimórficamente.
 */
public class ProcesoCPU extends Proceso {
    private int ciclosCPU;
    private int prioridad;

    public ProcesoCPU(int pid, String nombre) {
        super(pid, nombre);
        this.ciclosCPU = 100;
        this.prioridad = 1;
    }

    public ProcesoCPU(int pid, String nombre, int ciclosCPU, int prioridad) {
        super(pid, nombre);
        this.ciclosCPU = ciclosCPU;
        this.prioridad = prioridad;
    }

    public int getCiclosCPU() { return ciclosCPU; }
    public int getPrioridad() { return prioridad; }
    public void setCiclosCPU(int ciclosCPU) { this.ciclosCPU = ciclosCPU; }
    public void setPrioridad(int prioridad) { this.prioridad = prioridad; }

    /**
     * Ejecuta el proceso CPU mostrando sus detalles
     */
    @Override
    public void ejecutar() {
        System.out.println("Ejecutando proceso CPU: " + getNombre() +
                " (PID " + getPid() + "), ciclos: " + ciclosCPU +
                ", prioridad: " + prioridad);
    }

    @Override
    public String toString() {
        return super.toString() + " [CPU, ciclos=" + ciclosCPU + ", prioridad=" + prioridad + "]";
    }
}

