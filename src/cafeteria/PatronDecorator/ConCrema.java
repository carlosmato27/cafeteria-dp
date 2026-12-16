package cafeteria.PatronDecorator;

import cafeteria.modelos.Producto;

public class ConCrema extends AgregadoDecorator {
    public ConCrema(Producto bebida) {
        super(bebida);
    }
    
    @Override
    public String getDescripcion() {
        return bebida.getDescripcion() + ", con Crema";
    }
    
    @Override
    public double getPrecio() {
        return bebida.getPrecio() + 2.00; // Costo adicional de la crema
    }
}