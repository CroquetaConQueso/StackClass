public class Nodo {
    private Tarea tarea;
    private Nodo siguiente;

    public Nodo(){}
    public Nodo(Tarea t){
        this.tarea=t;
        this.siguiente=null;
    }
    public void setTarea(Tarea t){
        this.tarea = t;
    }
    public Tarea getTarea(){
        return this.tarea;
    }
    public Nodo getSiguiente(){
        return this.siguiente;
    }

    public void setSiguiente(Nodo siguiente){
        this.siguiente = siguiente;
    }

    @Override
    public String toString() {
        return tarea.getNombre()+" "+tarea.getDescripcion()+" "+tarea.getPrioridad();
    }
}
