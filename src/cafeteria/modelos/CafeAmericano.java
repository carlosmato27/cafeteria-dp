package cafeteria.modelos;

public class CafeAmericano extends Producto {
    public CafeAmericano() {
        descripcion = "Cafe Americano";
    }
    
    @Override
    public double getPrecio() {
        return 5.50; // Precio base en Soles
    }
}