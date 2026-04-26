package domino;

public class Colaconpr <T>{
    private static final int capacidadmax = 100;
    private class Elemento extends Comparable{
        public T dato;
        public int prioridad;
        public int orden;
        public Elemento (T dato, int prioridad, int orden){
            this.dato = dato;
            this.prioridad = prioridad; 
            this.orden = orden;
        }
        @Override
        public int compareTo(Elemento otro) {
            if (this.prioridad < otro.prioridad)
                return -1;
            else if (this.prioridad > otro.prioridad)
                return 1;
            else if( this.orden < otro.orden)
                return -1;
        }
    }
    private Monticulo<Elemento> cola;
    private static int ordenLlegada=0;
    public Colaconpr(){
    cola = new Monticulo<>(Elemento);
    }
    public void poner (T dato, int prioridad){
        cola.poner(new Elemento(dato, prioridad, -ordenLlegada));///oreden de llegada -1,-2-3
        ordenLlegada++ ;
       }
}
