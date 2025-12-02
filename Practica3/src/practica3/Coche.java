
package practica3;

import java.util.Objects;

public class Coche implements Comparable<Coche>{
    //atributos
    private String nombreDmarca;//nombre de la mar
    private String modelo;//modelo
    private String color;//color coche
    private String matricula;//matricula

//constructor 
    public Coche(String nombreDmarca, String modelo, String color, String matricula) {
        this.nombreDmarca = nombreDmarca;
        this.modelo = modelo;
        this.color = color;
        this.matricula = matricula;
    }
//metodos getters y setters 
    public String getNombreDmarca() {
        return nombreDmarca;
    }

    public void setNombreDmarca(String nombreDmarca) {
        this.nombreDmarca = nombreDmarca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
//metodo toString 
    @Override
    public String toString() {
        return "[Marca: "+ nombreDmarca 
                +" Modelo:"+ modelo
                +" Color: "+color
                +" Matricula: "+matricula+ "]";
        }

    @Override
    public int compareTo(Coche otroCoche) {
        return this.matricula.compareTo(otroCoche.getMatricula());
        // Comparamos la matrícula de 'este' coche contra el 'otro'
        // Esto devuelve:
        //  - negativo: si esta matrícula va antes (izquierda)
        //  - cero: si son iguales
        //  - positivo: si esta matrícula va después (derecha)
    }
        
    @Override
    public boolean equals(Object obj) {
        
        if (this == obj) return true;//si el este es igual a obj significa que es el mismo obj
        if (obj == null || getClass() != obj.getClass()) return false;//verificamos de que no sea null y que si sea de la misma clase
        Coche other = (Coche) obj;
    
        //Compara todos los atributos para determinar si son el MISMO coche
        return this.getMatricula().equals(other.getMatricula()) ;
    }

    // Siempre que sobrescribes equals(), debes sobrescribir hashCode()
    @Override
    public int hashCode() {
        // Usa los mismos campos que usaste en equals()
        return Objects.hash( matricula); 
    }
}
