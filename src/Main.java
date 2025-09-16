// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        Tarea t1 = new TareaP("Jamon","Comida",2,"Salud");
        Tarea t2 = new TareaD("Cocinar","Hacer Comida",4,"Cafe");
        PilaTareas pila = new PilaTareas();
        pila.Insertar(t1);
        pila.Insertar(t2);

        System.out.println("Cafe");
        pila.Muestra();
        pila.Eliminar(t2);
        pila.Muestra();
        }
    }
