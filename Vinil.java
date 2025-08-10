public class Vinil extends Producto {
    public boolean cd=true;
    public int duracion;
    public String color;

    //Constructor de la clase Vinil
    public Vinil(String nombre, double precio, int stock, String era,  boolean cd, int duracion, String color) {
        super(nombre, precio, stock, era);
        this.cd = cd;
        this.duracion = duracion;
        this.color = color;
    }

    // Getters y setters para las nuevas propiedades
    public boolean getCd(){
        return cd;
    }

    public void setCd(boolean cd) {
        this.cd = cd;
    }
    
    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}