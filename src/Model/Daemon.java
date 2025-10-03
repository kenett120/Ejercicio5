package Model;

/**
 * Nombre: Kenett Ortega
 * Carnet: 25777
 * Curso: CC2008 - Programación Orientada a Objetos
 * Clase: Daemon
 * Descripción: Representa procesos que corren en segundo plano (Daemon). Hereda de
 *              Proceso y permite ejecución polimórfica.
 */
public class Daemon extends Proceso {
    private String servicio;
    private int intervalo;

    public Daemon(int pid, String nombre) {
        super(pid, nombre);
        this.servicio = "Registro";
        this.intervalo = 1000;
    }

    public Daemon(int pid, String nombre, String servicio, int intervalo) {
        super(pid, nombre);
        this.servicio = servicio;
        this.intervalo = intervalo;
    }

    public String getServicio() { return servicio; }
    public int getIntervalo() { return intervalo; }
    public void setServicio(String servicio) { this.servicio = servicio; }
    public void setIntervalo(int intervalo) { this.intervalo = intervalo; }

    /**
     * Ejecuta el daemon mostrando sus detalles
     */
    @Override
    public void ejecutar() {
        System.out.println("Ejecutando daemon: " + getNombre() +
                " (PID " + getPid() + "), servicio: " + servicio +
                ", intervalo: " + intervalo + "ms");
    }

    @Override
    public String toString() {
        return super.toString() + " [Daemon, servicio=" + servicio + ", intervalo=" + intervalo + "]";
    }
}

