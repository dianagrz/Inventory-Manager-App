import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.EtchedBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class Main {
    //Variables estaticas imagen y tienda
    static Swiftiestore tienda = new Swiftiestore();
    static ImageIcon imagen = new ImageIcon("poster.jpg");

    //Metodo para agregar el panel de info de un producto a panelInvenatario
    public static void agregarPanel(Producto producto, JPanel panelInventario, JFrame frame) {
        //crea el panel
        JPanel p = new JPanel(new GridLayout(2, 2));
        JLabel nombreArticulo = new JLabel(producto.getNombre());
        JSpinner nuevoStock = new JSpinner(new SpinnerNumberModel(producto.getStock(), 0, 1000, 1));
        JLabel stockActual = new JLabel("Stock actual: " + producto.getStock());
        JButton cambiarStock = new JButton("Actualizar Stock");
        p.add(nombreArticulo);
        p.add(nuevoStock);
        p.add(stockActual);
        p.add(cambiarStock);
        p.setPreferredSize(new Dimension(900, 50));
        p.setMaximumSize(new Dimension(900, 50));
        panelInventario.add(p);
        frame.setVisible(true);

        //Permite actualizar la cantidad en stock de un producto desde la interfaz grafica
        cambiarStock.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int nuevoValor = (Integer) nuevoStock.getValue();
                //Si se cambia el stock a 0, se elimina el producto
                if (nuevoValor == 0) {
                    tienda.eliminarProducto(producto);
                    JOptionPane.showMessageDialog(frame, "Se elimino " + producto.getNombre() + " del inventario.",
                            "Articulo eliminado", 1);
                } else {
                    producto.setStock(nuevoValor);
                    stockActual.setText("Stock actual: " + producto.getStock());
                    JOptionPane.showMessageDialog(frame, "Se cambio la cantidad de stock de " + producto.getNombre() + " en el inventario.",
                            "Articulo modificado", 1);
                }
                //se genera el reporte al haber actualizado el producto
                tienda.generarReporte();
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setSize(1300, 690);
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        JPanel panelSelecciona = new JPanel();
        JPanel panelImagen = new JPanel();
        JPanel panelInventario = new JPanel();
        panelInventario.setLayout(new BoxLayout(panelInventario, BoxLayout.Y_AXIS));
        JPanel panelAgregar = new JPanel(new GridLayout(5, 4));
        panelAgregar.setBackground(new Color(232, 220, 238));
        panelSelecciona.setBackground(new Color(232, 220, 238));
        panelImagen.setBackground(new Color(232, 220, 238));

        frame.setContentPane(panelPrincipal);
        panelPrincipal.add(panelSelecciona, BorderLayout.NORTH);
        panelPrincipal.add(panelAgregar, BorderLayout.SOUTH);
        panelPrincipal.add(panelImagen, BorderLayout.WEST);

        //panel imagen
        JLabel labImagen = new JLabel();
        labImagen.setSize(400, 500);
        labImagen.setIcon(imagen);
        panelImagen.add(labImagen);

        //panel selecciona
        String[] albums = {"Todos", "Tortured Poets Department", "Midnights", "Evermore", "Folklore", "Lover", "Reputation", "1989", "Red", "Speak Now", "Fearless", "Taylor Swift (Debut)"};
        JLabel labSelecciona = new JLabel("Selecciona un album para ver sus articulos: ");
        JSpinner spinnerAlbums = new JSpinner();
        JButton verInventario = new JButton("Ver inventario");
        spinnerAlbums.setModel(new javax.swing.SpinnerListModel(albums));
        panelSelecciona.add(labSelecciona);
        panelSelecciona.add(spinnerAlbums);
        panelSelecciona.add(verInventario);

        //panel inventario
        JLabel labInventario = new JLabel("Estos son los articulos disponibles para el album seleccionado: ");
        panelInventario.add(labInventario);
        JScrollPane scrollInventario = new JScrollPane(panelInventario);
        scrollInventario.setPreferredSize(new Dimension(700, 500));
        panelPrincipal.add(scrollInventario, BorderLayout.CENTER);

        //Permite actualizar el inventario y filtrarlo segun un album seleccionado con spinnerAlbums
        verInventario.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelInventario.removeAll(); 
                panelInventario.add(labInventario);
                String era = (String)spinnerAlbums.getValue();
                //filtra cuales productos se muestran segun la era seleccionada
                if (era == "Todos"){
                    for (Producto producto: tienda.getProductos()){
                        agregarPanel(producto, panelInventario, frame);
                    }
                } else {
                    for (Producto producto: tienda.getProductos()){
                        if (producto.getEra() == era){
                            agregarPanel(producto, panelInventario, frame);
                        }
                    }
                }

                //cambia la imagen y el color de fondo segun el album seleccionado
                if (era == "Todos"){
                    imagen = new ImageIcon("poster.jpg");
                    labImagen.setIcon(imagen);
                    panelAgregar.setBackground(new Color(232, 220, 238));
                    panelSelecciona.setBackground(new Color(232, 220, 238));
                    panelImagen.setBackground(new Color(232, 220, 238));
                } else if (era == "Taylor Swift (Debut)"){
                    imagen = new ImageIcon("debut.jpg");
                    labImagen.setIcon(imagen);
                    panelAgregar.setBackground(new Color(202,247,226));
                    panelSelecciona.setBackground(new Color(202,247,226));
                    panelImagen.setBackground(new Color(202,247,226));
                } 
                else if (era == "Fearless"){
                    imagen = new ImageIcon("fearless.jpg");
                    labImagen.setIcon(imagen);
                    panelAgregar.setBackground(new Color(242,204,143));
                    panelSelecciona.setBackground(new Color(242,204,143));
                    panelImagen.setBackground(new Color(242,204,143));
                }
                else if (era == "Speak Now"){
                    imagen = new ImageIcon("speaknow.jpg");
                    labImagen.setIcon(imagen);
                    panelAgregar.setBackground(new Color(232, 220, 238));
                    panelSelecciona.setBackground(new Color(232, 220, 238));
                    panelImagen.setBackground(new Color(232, 220, 238));
                }
                else if (era == "Red"){
                    imagen = new ImageIcon("red.jpg");
                    labImagen.setIcon(imagen);
                    panelAgregar.setBackground(new Color(222,60,75));
                    panelSelecciona.setBackground(new Color(222,60,75));
                    panelImagen.setBackground(new Color(222,60,75));
                }
                else if (era == "1989"){
                    imagen = new ImageIcon("1989.jpg");
                    labImagen.setIcon(imagen);
                    panelAgregar.setBackground(new Color(206,253,255));
                    panelSelecciona.setBackground(new Color(206,253,255));
                    panelImagen.setBackground(new Color(206,253,255));
                }
                else if (era == "Reputation"){
                    imagen = new ImageIcon("reputation.jpg");
                    labImagen.setIcon(imagen);
                    panelAgregar.setBackground(new Color(108,117,125));
                    panelSelecciona.setBackground(new Color(108,117,125));
                    panelImagen.setBackground(new Color(108,117,125));
                }
                else if (era == "Lover"){
                    imagen = new ImageIcon("lover.jpg");
                    labImagen.setIcon(imagen);
                    panelAgregar.setBackground(new Color(255, 194, 209));
                    panelSelecciona.setBackground(new Color(255, 194, 209));
                    panelImagen.setBackground(new Color(255, 194, 209));
                }
                else if (era == "Folklore"){
                    imagen = new ImageIcon("folklore.jpg");
                    labImagen.setIcon(imagen);
                    panelAgregar.setBackground(new Color(206,211,220));
                    panelSelecciona.setBackground(new Color(206,211,220));
                    panelImagen.setBackground(new Color(206,211,220));
                }
                else if (era == "Evermore"){
                    imagen = new ImageIcon("evermore.jpg");
                    labImagen.setIcon(imagen);
                    panelAgregar.setBackground(new Color(180,149,148));
                    panelSelecciona.setBackground(new Color(180,149,148));
                    panelImagen.setBackground(new Color(180,149,148));
                }
                else if (era == "Midnights"){
                    imagen = new ImageIcon("midnights.jpg");
                    labImagen.setIcon(imagen);
                    panelAgregar.setBackground(new Color(187,213,237));
                    panelSelecciona.setBackground(new Color(187,213,237));
                    panelImagen.setBackground(new Color(187,213,237));
                }
                else if (era == "Tortured Poets Department"){
                    imagen = new ImageIcon("ttpd.jpg");
                    labImagen.setIcon(imagen);
                    panelAgregar.setBackground(new Color(244, 241, 222));
                    panelSelecciona.setBackground(new Color(244, 241, 222));
                    panelImagen.setBackground(new Color(244, 241, 222));
                }

                //actualiza ls paneles para mostrar los cambios
                panelInventario.revalidate();
                panelInventario.repaint();
                panelImagen.revalidate();
                panelImagen.repaint();
            }
        });

        //Agregar
        panelAgregar.setBorder(BorderFactory.createCompoundBorder(new EmptyBorder(5, 5, 5, 5),  new EtchedBorder()));
        panelAgregar.setPreferredSize(new Dimension(1200, 150));
        JLabel labAgrega = new JLabel("Agregar nuevo producto:");
        String[] tipo = {"Merch", "Disco"};
        JLabel labTipo = new JLabel("Tipo de producto");
        JSpinner spinnerTipo = new JSpinner(new javax.swing.SpinnerListModel(tipo));
        JLabel labAlbum = new JLabel("Album: ");
        String[] soloAlbums = {"Tortured Poets Department", "Midnights", "Evermore", "Folklore", "Lover", "Reputation", "1989", "Red", "Speak Now", "Fearless", "Taylor Swift (Debut)"};
        JSpinner spinnerAlbum = new JSpinner(new javax.swing.SpinnerListModel(soloAlbums));
        JLabel labNombre = new JLabel("Nombre del articulo: ");
        JTextField tfNombre = new JTextField(5);
        JLabel labCantidad = new JLabel("Cantidad: ");
        JSpinner spinnerCantidad = new JSpinner(new SpinnerNumberModel(1, 1, 1000, 1));
        JLabel labVenta = new JLabel("En venta: ");
        String[] siono = {"SI", "NO"};
        JSpinner spinnerVenta = new JSpinner(new javax.swing.SpinnerListModel(siono));
        JButton btnAgregar = new JButton("Agregar producto");
        JLabel labPrecio = new JLabel("Precio: ");
        JTextField tfPrecio = new JTextField();

        JLabel labOpcion1 = new JLabel("Es una prenda?: ");
        String[] CD = { "CD", "Vinil"};
        JSpinner spinnerOpcion1 = new JSpinner(new javax.swing.SpinnerListModel(siono));
        JLabel labOpcion2 = new JLabel("Piezas incluidas: ");
        JTextField tfOpcion2 = new JTextField();
        JLabel labOpcion3 = new JLabel("Distribuidor:  ");
        JTextField tfOpcion3 = new JTextField();

        panelAgregar.add(labAgrega);
        panelAgregar.add(new JLabel());
        panelAgregar.add(labTipo);
        panelAgregar.add(spinnerTipo);
        panelAgregar.add(labNombre);
        panelAgregar.add(tfNombre);
        panelAgregar.add(labOpcion1);
        panelAgregar.add(spinnerOpcion1);
        panelAgregar.add(labAlbum);
        panelAgregar.add(spinnerAlbum);
        panelAgregar.add(labOpcion2);
        panelAgregar.add(tfOpcion2);
        panelAgregar.add(labCantidad);
        panelAgregar.add(spinnerCantidad);
        panelAgregar.add(labOpcion3);
        panelAgregar.add(tfOpcion3);
        panelAgregar.add(labPrecio);
        panelAgregar.add(tfPrecio);
        panelAgregar.add(new JLabel());
        panelAgregar.add(btnAgregar);

        //Cambia los campos requeridos segun si el producto sera de la clase Merch o Vinil
        spinnerTipo.addChangeListener(new ChangeListener() {      
            @Override
            public void stateChanged(ChangeEvent e) {
                if (spinnerTipo.getValue() == "Merch"){
                    labOpcion1.setText("Es una prenda?: ");
                    spinnerOpcion1.setModel(new javax.swing.SpinnerListModel(siono));
                    labOpcion2.setText("Piezas incluidas: ");
                    labOpcion3.setText("Distribuidor:  ");
                } else {
                    labOpcion1.setText("Vinil o CD?: ");
                    spinnerOpcion1.setModel(new javax.swing.SpinnerListModel(CD));
                    labOpcion2.setText("Duracion (min):");
                    labOpcion3.setText("Color: ");
                }
            }
        });

        //Crea un objeto de la clase producto con la informacion solicitada y lo agrega a tienda
        btnAgregar.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    String era = (String) spinnerAlbum.getValue();
                    String nombre = tfNombre.getText();
                    int stock = (Integer)spinnerCantidad.getValue();
                    double precio = Double.parseDouble(tfPrecio.getText());
                    boolean op1;
                    String op3 = tfOpcion3.getText();

                    if (spinnerTipo.getValue() == "Merch"){
                        op1 = ((String) spinnerAlbum.getValue() == "SI");
                        int op2 = Integer.parseInt(tfOpcion2.getText());
                        Merch producto = new Merch(nombre, precio, stock, era, op1, op2, op3);
                        tienda.agregarProducto(producto);
                        JOptionPane.showMessageDialog(frame, 
                        "Se agrego " + producto.getNombre() + " al inventario. Haz clic en 'Ver inventario' para actualizar la lista", 
                        "Nuevo Articulo", 1);
                    } else {
                        op1 = ((String) spinnerAlbum.getValue() == "CD");
                        int op2 = Integer.parseInt(tfOpcion2.getText());
                        Vinil producto = new Vinil(nombre, precio, stock, era, op1, op2, op3);
                        tienda.agregarProducto(producto);
                        JOptionPane.showMessageDialog(frame, 
                        "Se agrego " + producto.getNombre() + " al inventario. Haz clic en 'Ver inventario' para actualizar la lista", 
                        "Nuevo Articulo", 1);
                    }

                    //Resetea los campos a llenar 
                    tfNombre.setText("");
                    tfPrecio.setText("");
                    tfOpcion2.setText("");
                    tfOpcion3.setText("");
                    spinnerCantidad.setValue(1);

                    tienda.generarReporte();

                } catch (Exception ex){
                    JOptionPane.showMessageDialog(frame, 
                        "Ocurrio un error. Por favor revisa que estes ingresando los datos correctamente.", 
                        "Error", 1);
                }
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH); 
        frame.setVisible(true);
    }
}