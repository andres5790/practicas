import java.util.Stack;

public class Fila {
     private Stack <supermercado>fil;
      public Fila(){
          fil=new Stack<>();
      }

    public void push(supermercado p){
          fil.push(p);
    }
    public supermercado pop() throws Exception {
        if (fil.isEmpty())
            throw new Exception("No existe elementos en la pila");
        return fil.pop();
    }
    public supermercado peek() throws Exception {
        if (fil.isEmpty())
            throw new Exception("No existe elementos en la pila");

        return fil.peek();
    }

    public String listarTodos(){
        String resultado="";

        for (int i=fil.size()-1; i>=0; i--){
            resultado+= fil.get(i).toString();
        }
        return resultado.length()!=0?resultado:"No hay elementos";
    }

}
