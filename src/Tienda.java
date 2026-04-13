import java.util.ArrayList;
import java.util.PriorityQueue;

public class Tienda {
     private PriorityQueue< Capcom >cola;

     public Tienda(){
         cola= new PriorityQueue<>();
     }

     public void encolar( Capcom juego){
         cola.add(juego);
     }

     public  Capcom desencolar() throws Exception {
         if (cola.isEmpty()){
             throw new Exception("ya no hay mas juegos");
         }
         return cola.poll();
     }

     public ArrayList<Capcom> listar(){
         return new ArrayList<Capcom>(cola);
     }

}


