import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;

public class Swiftiestore {
    private ArrayList<Producto> listastock = new ArrayList<>();

    public void agregarProducto(Producto producto) {
        listastock.add(producto);
    }   

    public ArrayList<Producto> getProductos() {
        return listastock;
    }

    public void eliminarProducto(Producto producto){
        listastock.remove(producto);
    }

    //Método para generar un reporte en un archivo de texto con el inventario
    public void generarReporte() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("inventario.txt"))) {
            for (Producto producto : listastock) {
                if (producto instanceof Merch){
                    writer.write("Nombre: " + producto.getNombre() + "\n" + "Precio: " + producto.getPrecio() + "\n" +
                                 "Era: " + producto.getEra() + "\n" + "Stock: " + producto.getStock() + "\n" + 
                                 "DESCRIPCIÓN" + "\n" + "Prenda: " + ((Merch) producto).getPrenda() + "\n" + 
                                 "Piezas: " + ((Merch) producto).getPiezas() + "\n"+ "Distribuidor: " + ((Merch) producto).getDistribuidor() + "\n");
                } else if (producto instanceof Vinil){
                    writer.write("Nombre: " + producto.getNombre() + "\n" + "Precio: " + producto.getPrecio() + "\n" +
                         "Era: " + producto.getEra() + "\n" + "Stock: " + producto.getStock() + "\n" + 
                         "DESCRIPCIÓN" + "\n" + "Es CD: " + ((Vinil) producto).getCd() + "\n" + 
                         "Duración: " + ((Vinil) producto).getDuracion() + "\n"+ "Color: " + ((Vinil) producto).getColor() + "\n");
                }
                writer.newLine();
            }
        } catch (Exception e) {
            System.out.println("Error al generar el reporte: " + e.getMessage());
        }
    }
}