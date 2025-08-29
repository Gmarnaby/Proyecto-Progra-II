package Personajes;

//Clase para principal de los personajes
public class Personaje {
    
    //Definicion de los atributos del personaje
    private String nombre;
    private int salud;
    private int danio;
    private String habilidad;
    private String rutaImagen;
    private String categoria;
    
    //Constructor del personaje  
    public Personaje(String nombre, int salud, int danio, String habilidad, String rutaImagen, String categoria) {
        //Iguala el valor de la clase padre del personaje 
        this.nombre = nombre;
        this.salud = salud;
        this.danio = danio;
        this.habilidad = habilidad;
        this.rutaImagen = rutaImagen;
        this.categoria = categoria;
    }

    // Métodos Getter
    public String getNombre() { return nombre; }
    public int getSalud() { return salud; }
    public int getDanio() { return danio; }
    public String getHabilidad() { return habilidad; }
    public String getRutaImagen() { return rutaImagen; }
    public String getCategoria() { return categoria; }
}