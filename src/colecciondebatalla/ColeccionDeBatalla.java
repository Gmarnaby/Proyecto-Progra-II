package colecciondebatalla;

//importa todo lo necesario para que le codigo funcione
import Personajes.Guerrero;
import com.formdev.flatlaf.FlatDarkLaf;
import Personajes.Asesino;
import Personajes.AsesinoEvo;
import Personajes.Tirador;
import Personajes.TiradorEvo;
import Personajes.Tanque;
import Personajes.TanqueEvolucionado;
import Personajes.GuerreroEvolucionado;
import Personajes.MagoDeFuego;
import Personajes.Mago;
import Personajes.Personaje;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

//Clase principal del programa
public class ColeccionDeBatalla extends JFrame {
    
    //Clase para manejar todo lo grafico
    public ColeccionDeBatalla() {
       super("Colección de Batalla");
       
    //Configuración de la ventana
    setSize(500, 1000);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    
    //Usar BorderLayout para la ventana principal
    setLayout(new BorderLayout());

    //Panel para poder navegar entre los personajes
    JPanel panelPersonajes = new JPanel(new GridLayout(0, 2));
    JScrollPane scrollPane = new JScrollPane(panelPersonajes);

    //Obtener y agregar las categorías a un JComboBox
    String[] categorias = {"Todos", "Tirador", "Mago", "Tanque","Asesino","Guerrero"};
    JComboBox<String> filtroCategorias = new JComboBox<>(categorias);

    //Agregar un listener para detectar cambios en la selección
    filtroCategorias.addActionListener(e -> {
        String categoriaSeleccionada = (String) filtroCategorias.getSelectedItem();
        actualizarAlbum(categoriaSeleccionada);
    });

    //Agregar el combo box a la parte superior de la ventana
    add(filtroCategorias, BorderLayout.NORTH);
    
    //Agregar el panel de personajes al centro de la ventana
    add(scrollPane, BorderLayout.CENTER);
    
    //Inicia el álbum con todos los personajes
    actualizarAlbum("Todos");
}
    //Funcion para actualizar el album o la ventana
    private void actualizarAlbum(String categoria) {
        
    //Referencia al panel donde se muestran los personajes
    JPanel panelPersonajes = (JPanel) ((JScrollPane) this.getContentPane().getComponent(1)).getViewport().getView();
    panelPersonajes.removeAll(); //Limpia los personajes anteriores
    
    //Obtiene todos los personajes de tu método crearPersonajes()
    List<Personaje> todosLosPersonajes = crearPersonajes();
    
    // Recorre la lista y agrega solo los que coinciden con la categoría
    for (Personaje p : todosLosPersonajes) {
        if (categoria.equals("Todos") || p.getCategoria().equals(categoria)) {
            panelPersonajes.add(crearPanelPersonaje(p));
        }
    }
    
    //Vuelve a dibujar el panel para que muestre los cambios
    panelPersonajes.revalidate();
    panelPersonajes.repaint();
}
    //crea el listado de personajes
    private List<Personaje> crearPersonajes() {
        List<Personaje> lista = new ArrayList<>();
        lista.add(new Guerrero("Guerrero", 150, 20, "Ataque con espada", "imagenes/guerrero.png"));
        lista.add(new Mago("Mago", 150, 20, "Hechizo", "imagenes/mago.png"));
        lista.add(new MagoDeFuego("Mago de fuego", 150, 20, "Bola de Fuego", "imagenes/magodefuego.png"));
        lista.add(new GuerreroEvolucionado("Guerrero Evo" ,150 , 50, "Ataque con espada rayo", "imagenes/guerreroevo.png"));
        lista.add(new Tanque("Tanque", 400, 15, "Escudo", "imagenes/tanque.png"));
        lista.add(new TanqueEvolucionado("Tanque Evo", 500, 20, "Escudo Max", "imagenes/tanqueevo.png" ));
        lista.add(new Tirador("Tirador", 100, 75, "Tiro Mortal", "imagenes/tirador.png"));
        lista.add(new TiradorEvo("Tirador Evo", 125, 100,"Tiro Sobrecargado", "imagenes/tiradorevo.png"));
        lista.add(new Asesino("Asesino" ,200, 175, "Caza","imagenes/asesino.png"));
        lista.add(new AsesinoEvo("Asesino Evo", 250, 200, "Caza mejorada", "imagenes/asesinoevo.png"));
        return lista;
    }
    
    //Crea el panel para cada personaje
    private JPanel crearPanelPersonaje(Personaje p) {
        
        //Crea un jpanel para cada personaje
        JPanel panel = new JPanel(new BorderLayout());
    panel.setBorder(BorderFactory.createTitledBorder(p.getNombre()));

    //Obtiene la direccion de la imagen
    java.net.URL imageUrl = getClass().getClassLoader().getResource(p.getRutaImagen());
    
    //Cargar la imagen original
    ImageIcon iconOriginal = new ImageIcon(imageUrl);
    
    //Escalar la imagen a un tamaño predeterminado
    Image imagenEscalada = iconOriginal.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
    
    //Crea un nuevo ImageIcon con la imagen escalada
    ImageIcon iconEscalado = new ImageIcon(imagenEscalada);
    
    //Asignar el nuevo icono al JLabel
    JLabel labelImagen = new JLabel(iconEscalado);
    labelImagen.setHorizontalAlignment(SwingConstants.CENTER);
    panel.add(labelImagen, BorderLayout.NORTH);

    //Muestra las otras caracteristicas del personaje
    JTextArea areaCaracteristicas = new JTextArea();
    areaCaracteristicas.setEditable(false);
    areaCaracteristicas.setText("Salud: " + p.getSalud() + "\n"
                             + "Daño: " + p.getDanio() + "\n"
                             + "Habilidad: " + p.getHabilidad());
    panel.add(areaCaracteristicas, BorderLayout.CENTER);
    
    return panel;
    }
    public static void main(String[] args) {
        
   FlatDarkLaf.setup();
   
    javax.swing.SwingUtilities.invokeLater(() -> {
        new ColeccionDeBatalla().setVisible(true);
    });
    } 
}
