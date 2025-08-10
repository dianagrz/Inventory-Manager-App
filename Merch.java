public class Merch extends Producto{
    public boolean prenda;
    public double piezas;
    public String distribuidor;

    //Constructor de la clase Merch
    public Merch(String nombre, double precio, int stock, String era, boolean prenda, double piezas, String distribuidor) {
        super(nombre, precio, stock, era);
        this.prenda = prenda;
        this.piezas = piezas;
        this.distribuidor=distribuidor;
    }

    // Getters y setters para las nuevas propiedades
    public boolean getPrenda() {
        return prenda;
    }

    public void setPrenda(boolean prenda) {
        this.prenda = prenda;
    }

    public double getPiezas() {
        return piezas;
    }

    public void setPiezas(double piezas) {
        this.piezas = piezas;
    }

    public String getDistribuidor() {
        return era;
    }

    public void setDistribuidor(String distribuidor) {
        this.distribuidor = distribuidor;
    }
}
