package domino;

public class Monticulo <T extends Comparable> {
    private  T[] elementos;
     private int size;

     public Monticulo(){
     this.size=0;
        this.elementos=(T[]) new Comparable[100];
     }
     public Monticulo(T[] array){
        elementos = array;

     }
     

     public int mayor(){
        return elementos[0];
     }

     public int quitar(){
        int m = elementos[0];
        elementos[0]=elementos[size-1];// elementos[0] = elementos[--size];
        size--;
        hundir(0);
        return m;
     }

     public void hundir(T[] i){//nlogn bajar hasta abajo
        boolean esMonticulo = false;
        int pmayor= 0 ;
        T aux;
        do {
        
        int derecha = 2*i+2;
        int izquierda = 2*i+1;
      
        if(izquierda >= size)//es una hoja, ult
             esMonticulo = true;

        else if (derecha == size)//solo un hijo, izq
            pmayor = izquierda;

        else if ((Comparable<T>)elementos[izquierda].compareTo(elementos [derecha]) == 1){//izq mayor que derecha
             pmayor = izquierda;
        }
        else 
            pmayor = derecha; //hijo mayor
          
        
        if ((Comparable<T>)elementos[i].compareTo(elementos[pmayor]) ==1 )//ya es monticulo//raiz(padre) mayor q hijo mayor
            esMonticulo = true;

        else { //ordenar, hundir
            aux = elementos[i];
            elementos [i]= elementos[pmayor];
            elementos[pmayor]= aux;
            i =pmayor;
            
        }
     } while(!esMonticulo );
    }


    public void poner(T[] e){//se inserta al final, flotar elemento
       
        elementos[size++] = e;// e esta en la size-1
        flotar(size-1);
    }

    public void flotar(int i ){
         boolean esMonticulo=false;
         int padre = (i-1)/2;
        T aux;

     do {
         if( i==0 ) //es raiz
            esMonticulo = true;
        if((Comparable<T>)elementos[i].compareTo(elementos[padre])!= 1){ //estan colocados//Cambiar/ a!= b -> -1 a = b->0?
            esMonticulo = true;
        }
        else {
           aux = elementos[i];
            elementos[i] = elementos[padre];
            elementos[padre] = aux;
            i = padre;
        }
    
     }while(!esMonticulo);

    }


    public Monticulo (T [] array){
        size = array.length;
       elementos  =array;
       monticulizar();
    }

    public void monticulizar(){ //t(n)

       for(int i = (size)/2; i>=0; i--)
        //primero que no es una hoja
        hundir(i);
    }

    public static <T extends Comparable > T[] ordenar (T [] array){
        Monticulo m = new Monticulo<>(array);
        for (int i = 1; i < array.length; i++){
            m.quitar();
        return array;
        }
       
    }



}
public class Colaconpr<T>{
    
}
