public class PilaTareas {
    private Nodo top;
    //private final ArrayList<Tarea> laPilaTareas = new ArrayList<>();
    //Inserta

    public PilaTareas(){}
    public PilaTareas(Nodo top){
        this.top = null;
    }

    public void Insertar(Tarea t){
        Nodo nuevoNodo = new Nodo(t);
        if(Verificar()){
            top = nuevoNodo;
        }else{
            nuevoNodo.setSiguiente(top);
            top = nuevoNodo;
        }
    }
    //Elimina
    public void Eliminar(Tarea t){
        if(Verificar()){
            System.out.println("La lista esta vacia");
        }else{
            top = top.getSiguiente();
        }
    }
    //Muestra
    public void Muestra(){
        Nodo aux = top;
        while(aux != null){
            System.out.println(aux);
            aux = aux.getSiguiente();
        }
    }
    //Verifica
    public boolean Verificar(){
        return top == null;
    }

}
