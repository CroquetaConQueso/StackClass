public class TareaD extends Tarea{
    private String nombre;
    private String descripcion;
    private int prioridad;
    private String modulo;

    public TareaD(String nombre, String descripcion, int prioridad,String modulo) {
        super(nombre, descripcion,prioridad);
        this.modulo = modulo;
    }

    public String getNombre(){
        return this.nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getDescripcion(){
        return this.descripcion;
    }

    public void setDescripcion(String descripcion){
        this.descripcion = descripcion;
    }

    public int getPrioridad() {
        return this.prioridad;
    }

    public void setPrioridad(int prioridad){
        this.prioridad=prioridad;
    }

    public String getModulo(){
        return this.modulo;
    }

    public void setModulo(String modulo){
        this.modulo = modulo;
    }

}
