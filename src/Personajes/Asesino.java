package Personajes;


//Subclase que hereda de perosonaje
public class Asesino extends Personaje {
    
    //Constructor de la subclase
    public Asesino(String nombre, int salud, int danio, String habilidad, String rutaImagen){
    
    //Construcor de la clase padre    
    super(nombre, salud, danio, habilidad, rutaImagen,"Asesino");    
    } 
}
