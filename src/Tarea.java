public abstract class Tarea {
    private String nombre;
    private String descripcion;
    private int prioridad;

    public Tarea(String nombre, String descripcion, int prioridad) {
    }

    public abstract String getNombre();

    public abstract String getDescripcion();
    public abstract int getPrioridad();
}
