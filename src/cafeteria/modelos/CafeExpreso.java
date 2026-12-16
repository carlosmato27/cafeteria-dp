package cafeteria.modelos;

public class CafeExpreso extends Producto {
    public CafeExpreso() {
        descripcion = "Cafe Expreso";
    }
    
    @Override
    public double getPrecio() {
        return 4.50; // Precio base en Soles
    }
}