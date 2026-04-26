package aplicacion;
import domino.*;

public class Main {
    public static void main(String[] args) {
           Integer[] ordenado = Monticulo.ordenar(new Integer[](3,4,6,8,2,8,5));
        for(int i = 0 ; i<ordenado.length ; i++){
            System.out.println(ordenado[i]);
        }
    }
}
