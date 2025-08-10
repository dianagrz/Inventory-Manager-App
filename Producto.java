public abstract class Producto implements IProducto {
    public String nombre;
    public double precio;
    private int stock ;
    public String era;

    //Constructor de la clase Producto
    public Producto(String nombre, double precio, int stock, String era) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.era=era;
    }

    @Override
    public String getNombre() { //devuelve el nombre del producto.
        return nombre;
    }

    @Override
    public double getPrecio(){ //devuelve el precio del producto.
        return precio;
    }

    @Override
    public int getStock(){ //devuelve la cantidad en stock del producto
        return stock;
    }

    public void setStock(int stock){ //establece la cantidad en stock del producto
        this.stock = stock;
    }

    public String getEra(){ //devuelve la era del producto
        return era;
    }
}
