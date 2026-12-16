package cafeteria.PatronDecorator;

import cafeteria.modelos.Producto;

// Clase base para los decoradores (mantiene la herencia de Producto)
public abstract class AgregadoDecorator extends Producto {
    protected Producto bebida; // Composición
    
    public AgregadoDecorator(Producto bebida) {
        this.bebida = bebida;
    }
    
    @Override
    public abstract String getDescripcion();
}