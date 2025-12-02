
package practica3;


public class Cola<T1> {
    private    Nodo<T1> frente, fin;
    private    int tam;
    
    //constructores
    public Cola() {
        this.frente = this.fin = null;
        this.tam = 0;
    }

    public int getTam() {
        return tam;
    }

    
    //
    public boolean esVacia() {
        // Si frente es null, no hay nodos, por lo tanto, está vacía.
        return fin == null;
    }
    //metodo insertar
    public void insertar(T1 dato) {
        // creamos referencia noddo
        Nodo<T1> nuevoNodo;
    
        //  Comprobar si la cola está vacía 
        if (esVacia()) {
            //hacemos que frente y fin referencien nuevoNodo creado
            this.frente=this.fin = nuevoNodo = new Nodo<>(dato);
        } else {
        
            this.fin.sig = nuevoNodo = new Nodo<>(dato);//creamos el nuevo nodo en fin.sig
            fin =fin.sig;//recorremos fin al nuevo nodo
            }
    
            // 3. Incrementar el tamaño de la cola
            tam++;
    }
    //
    public T1 eliminar(){
        if(esVacia()==false){
            T1 elem=frente.dato;
            frente=frente.sig;
            if(frente==null)
                fin=null;
            tam--;
            return elem;          
        }  
        return null;
    }
    //
    public T1 obtenerFrente() {
        return esVacia() ? null : frente.dato;
    }
    //bucar coche
    // Dentro de la clase Cola<T1>

    public boolean buscar(T1 dato){
        Nodo<T1> aux = frente;
    
        while(aux != null){
         //  Usa el método equals() que acabamos de definir en Coche
            if (aux.dato.equals(dato)) 
               return true;
        
         aux = aux.sig;
        }
     return false; // No encontrado
    }
    @Override
    public String toString() {
        // 1. Incluimos el tamaño al inicio, usando getTam()
        StringBuilder sb = new StringBuilder("Tamaño: " + getTam() + " | FRENTE -> "); 

        Nodo<T1> aux = frente;

        // 2. Recorremos toda la cola
        while (aux != null) {

            // Agregamos el dato del coche
            sb.append("[").append(aux.dato.toString()).append("]");

            // Lógica condicional: Si hay un siguiente nodo, agregamos la flecha.
            if (aux.sig != null) {
                sb.append(" -> ");
            }

            // Avanzamos al siguiente nodo.
            aux = aux.sig;
        }

        // Indicamos el final 
        sb.append(" <- FIN");

        return sb.toString();
    }
    
    //clase nodo cola
    class Nodo<T> {
        T dato;
        Nodo<T> sig;
 
        public Nodo(T dato) {
            this.dato = dato;//resive el dato 
            this.sig = null;//null porque se crea en el final
        }
        public Nodo(){
            this.dato=null;
            this.sig=null;
        }
    }
}
