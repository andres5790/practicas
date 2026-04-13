public class Capcom  implements Comparable <Capcom>{
    private String numero;
    private String nombre;
    private int precio;



    public Capcom(String numero, String nombre, int precio) {
        this.numero = numero;
        this.nombre = nombre;
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Capcom{" +
                "numero=" + numero +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +"\n"
                ;
    }
     public int compareTo(Capcom o){
        if (this.precio<o.precio)
            return 0;
        return -1;
     }
}
