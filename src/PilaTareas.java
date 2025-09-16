import java.lang.reflect.Array;
import java.util.ArrayList;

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
        if(!Verificar()){
            top = new Nodo(t);
        }else{
            nuevoNodo.setSiguiente(top);
            top = nuevoNodo;
        }
    }
    //Elimina
    public void Eliminar(Tarea t){
        if(!Verificar()){
            System.out.println("La lista esta vacia");
        }else{
            top = top.getSiguiente();
        }
    }
    //Muestra
    public void Muestra(){
        System.out.println(top);
    }
    //Verifica
    public boolean Verificar(){
        return top == null;
    }

}
