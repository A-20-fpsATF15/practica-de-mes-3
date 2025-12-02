/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package practica3;

/**
 *
 * @author ASUS
 * @param <T1>
 */
public class Arbol<T1 extends Comparable<T1>> {
    Nodo<T1> raiz;
    int tam;
    
    
    public Arbol() {
        raiz = null;
        tam = 0;
    }
    //insertar nodo
    public void insertar(T1 dato){
        
        
        if(raiz == null){
            raiz = new Nodo<>(dato,null);
            tam++;
        }
        else{
            Nodo<T1> aux = raiz;
            boolean band = true;
            
            while(band){
                int comparacion = dato.compareTo(aux.dato); // ✨ Paso 1: Guardamos la comparación

                if (comparacion == 0) { // Si es DUPLICADO (== 0), no insertamos y salimos
                    band = false; 
                }
                else if(comparacion < 0) // Si es MENOR (< 0), va a la IZQUIERDA
                {
                    if(aux.izq == null)
                    {
                        aux.izq = new Nodo<>(dato, aux);
                        tam ++;
                        band = false;
                    }
                    else
                        aux = aux.izq;

                }
                else // Si es MAYOR (> 0), va a la DERECHA
                {
                    if(aux.der == null)
                    {
                        aux.der = new Nodo<>(dato, aux);
                        tam ++;
                        band = false;
                    }
                    else
                        aux = aux.der;
                }   
            }
        }
    }
    //busca nodo y debuelve la busqueda 
    
    private Nodo<T1> buscarNodo(T1 dato){
        Nodo<T1> aux = raiz;
        while(aux != null){
            // 🔑 CORRECCIÓN: Comprobar si los contenidos son iguales
            if (dato.compareTo(aux.dato) == 0) 
                return aux; // ¡Encontrado!
            else{
                if(dato.compareTo(aux.dato) < 0)
                    aux = aux.izq;
                else
                    aux = aux.der;  
            }
        }
        return null;
    }
    //busca nodo y devuelve true / false 
    /*private boolean buscarNodo2(T1 dato){
        Nodo<T1> aux = raiz;
        while(aux!=null){
            if(dato.compareTo(aux.dato) == 0)
                return true;
            else{
                if(dato.compareTo(aux.dato) < 0)
                    aux=aux.izq;
                else
                    aux=aux.der;   
            }
        }
        return false ;
    } metodo reutilizando buscarnodo, verifica si existe devuelve true */
    public boolean existeCoche(T1 dato) {
        // Si buscarNodo no devuelve null, el elemento existe
        return buscarNodo(dato) != null; 
    }
    
    //eliminar nodo
    public boolean eliminar(T1 dato){
        Nodo<T1> aux=buscarNodo(dato);
        if(aux==null)return false;
        
        if(esHoja(aux))
            eliminaHoja(aux);
        
        else if(tieneUnHijo(aux))
            eliminaUnHijo(aux);
        
        else
            eliminaDosHijos(aux);
        
        return true;
    }
    //metodos de eliminar es hoja
    private boolean esHoja(Nodo<T1> aux){
        return (aux.izq==null && aux.der==null);
    }
    //si tiene un hijo
    private boolean tieneUnHijo(Nodo<T1> aux){//retorna verdadeero si tiene un solo hijo 
        return (aux.izq==null && aux.der!=null || aux.izq!=null && aux.der==null);
    }
    //elimina una hoja 
    private void eliminaHoja(Nodo<T1> aux){
        if(aux==raiz)
            raiz = null;
        else{
            if(aux==aux.padre.izq)
                aux.padre.izq = null;
            else
                aux.padre.der = null;
        }
        tam--;
    }
    //elimina un hijo si es 
    private void eliminaUnHijo(Nodo<T1> aux){
        if(aux==raiz){
            if(aux.izq != null)
                raiz=aux.izq;
            else
                raiz=aux.der;
        }
        else{
            if(aux.izq!=null){
                if(aux==aux.padre.izq)
                    aux.padre.izq = aux.izq;
                else
                    aux.padre.der = aux.izq;
                aux.izq.padre = aux.padre;  
            }
            else{
                if(aux==aux.padre.der)
                    aux.padre.der = aux.der;
                else
                    aux.padre.izq = aux.der;
                aux.der.padre = aux.padre;  
            }
        }
        tam--;
    }
    //elimina dos hijos 
    private void eliminaDosHijos(Nodo<T1> aux){
        Nodo<T1> aux2 = aux.izq;
        
        while(aux2.der!=null)
            aux2=aux2.der;
        
        aux.dato = aux2.dato;
        
        if(esHoja(aux2))
            eliminaHoja(aux2);
        else
            eliminaUnHijo(aux2);
            
        
    }
    //---metodos de ordenamiento
    //inorden
    public String inOrder(){
        return inOrder(this.raiz);
    }
    
    private String inOrder(Nodo<T1> aux){
        if(aux != null){
            return inOrder(aux.izq) + aux.dato + ", " + inOrder(aux.der);
        }
        return "";
    }
    //preorden 
    public String preOrder(){
        return preOrder(this.raiz);
    }
    
    private String preOrder(Nodo<T1> aux){
        if(aux != null){
            return aux.dato + ", " + preOrder(aux.izq) + preOrder(aux.der);
        }
        return "";
    }
    //postorden
    public String postOrder(){
        return postOrder(this.raiz);
    }
    
    private String postOrder(Nodo<T1> aux){
        if(aux != null){
            return postOrder(aux.izq) + postOrder(aux.der) + aux.dato + ", " ;
        }
        return "";
    }
    // Dentro de la clase Arbol<T1>

    @Override
    public String toString() {
        // 1. Inicializar un String para construir el resultado.
        String resultado = "";

        // 2. Agregar el TAMAÑO del árbol.
        // Usamos el tamaño y los indicadores para que el usuario sepa que hay datos.
        resultado += "🌳 Estado Actual del Árbol (Total de Nodos: " + tam + ")\n";
        resultado += "------------------------------------------------------\n";

        // 3. Agregar cada recorrido con su respectivo título.
        resultado += "Ordenado (InOrder): \n" + inOrder() + "\n\n";
        resultado += "PreOrden: \n" + preOrder() + "\n\n";
        resultado += "PostOrden: \n" + postOrder() + "\n";

        // 4. Retornar la cadena final.
        return resultado;
    }
    
    
    //clase nodo arbol
    class Nodo<T> {
        T dato;
        Nodo<T> izq;
        Nodo<T> der;
        Nodo<T> padre;

        public Nodo(T dato, Nodo<T> padre) {//NODO HIJOS
            this.dato = dato;
            this.izq = null;
            this.der = null;
            this.padre = padre;
        }

        public Nodo(T dato) {//NODO PADRE
            this.dato = dato;
            this.izq = null;
            this.der = null;
            this.padre = null;
        }
    }
    
}
