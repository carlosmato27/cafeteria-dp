package cafeteria.modelos;

// Abstracción base para todos los productos del sistema
public abstract class Producto {
    protected String descripcion = "Bebida desconocida";
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public abstract double getPrecio();
}