package cafeteria.PatronDecorator;

import cafeteria.modelos.Producto;

public class ConLeche extends AgregadoDecorator {
    public ConLeche(Producto bebida) {
        super(bebida);
    }
    
    @Override
    public String getDescripcion() {
        return bebida.getDescripcion() + ", con Leche";
    }
    
    @Override
    public double getPrecio() {
        return bebida.getPrecio() + 1.50; // Costo adicional de la leche
    }
}