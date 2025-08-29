
package programacionorientadaobjetos;


public class Persona {
    public String nombre;
    int edad;
    
    public Persona (String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
        
    }
  
    public Persona (String name){
        this.nombre = nombre;
    }
            
    public void Saludar (){
        System.out.println("Hola, mi nombre es:"+nombre);
    }
    
    
}
