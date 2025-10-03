package Model;

/**
 * Nombre: Kenett Ortega
 * Carnet: 25777
 * Curso: CC2008 - Programación Orientada a Objetos
 * Clase: ProcesoIO
 * Descripción: Representa procesos de Entrada/Salida (I/O). Hereda de Proceso
 *              y permite ejecutar tareas polimórficamente.
 */
public class ProcesoIO extends Proceso {
    private String dispositivo;
    private int tiempoEspera;

    public ProcesoIO(int pid, String nombre) {
        super(pid, nombre);
        this.dispositivo = "Disco";
        this.tiempoEspera = 50;
    }

    public ProcesoIO(int pid, String nombre, String dispositivo, int tiempoEspera) {
        super(pid, nombre);
        this.dispositivo = dispositivo;
        this.tiempoEspera = tiempoEspera;
    }

    public String getDispositivo() { return dispositivo; }
    public int getTiempoEspera() { return tiempoEspera; }
    public void setDispositivo(String dispositivo) { this.dispositivo = dispositivo; }
    public void setTiempoEspera(int tiempoEspera) { this.tiempoEspera = tiempoEspera; }

    /**
     * Ejecuta el proceso I/O mostrando sus detalles
     */
    @Override
    public void ejecutar() {
        System.out.println("Ejecutando proceso I/O: " + getNombre() +
                " (PID " + getPid() + "), dispositivo: " + dispositivo +
                ", tiempo de espera: " + tiempoEspera + "ms");
    }

    @Override
    public String toString() {
        return super.toString() + " [I/O, dispositivo=" + dispositivo + ", tiempoEspera=" + tiempoEspera + "]";
    }
}

