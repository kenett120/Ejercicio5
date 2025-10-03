package Model;

/**
 * Nombre: Kenett Ortega
 * Carnet: 25777
 * Curso: CC2008 - Programación Orientada a Objetos
 * Clase: Proceso
 * Descripción: Clase abstracta que define los atributos y métodos básicos de un proceso
 *              en el sistema operativo simulado. Permite ejecución polimórfica.
 */
public abstract class Proceso {
    private int pid;
    private String nombre;

    /**
     * Constructor de la clase Proceso
     * @param pid Identificador único del proceso
     * @param nombre Nombre del proceso
     */
    public Proceso(int pid, String nombre) {
        this.pid = pid;
        this.nombre = nombre;
    }

    public int getPid() { return pid; }
    public String getNombre() { return nombre; }
    public void setPid(int pid) { this.pid = pid; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    /**
     * Método abstracto que cada subclase debe implementar para ejecutar el proceso
     */
    public abstract void ejecutar();

    @Override
    public String toString() {
        return "Proceso[PID=" + pid + ", Nombre=" + nombre + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        if(!(obj instanceof Proceso)) return false;
        Proceso other = (Proceso) obj;
        return this.pid == other.pid;
    }
}


