public class TareaP extends Tarea{
    private String nombre;
    private String descripcion;
    private int prioridad;
    private String tipoPrueba;


    public TareaP(String nombre, String descripcion, int prioridad, String tipoPrueba) {
        super(nombre,descripcion,prioridad);
        this.tipoPrueba = tipoPrueba;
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

    public String getTipoPrueba(){
        return this.tipoPrueba;
    }

    public void setTipoPrueba(String tipoPrueba){
        this.tipoPrueba = tipoPrueba;
    }

}
