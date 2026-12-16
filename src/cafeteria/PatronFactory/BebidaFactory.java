package cafeteria.PatronFactory;

import cafeteria.modelos.Producto;
import cafeteria.modelos.CafeAmericano;
import cafeteria.modelos.CafeExpreso;

// IMPLEMENTACIÓN: Patrón Factory Method
public class BebidaFactory {
    public static Producto crearBebida(String tipo) {
        if (tipo == null) return null;
        
        if (tipo.equalsIgnoreCase("americano")) {
            return new CafeAmericano();
        } else if (tipo.equalsIgnoreCase("expreso")) {
            return new CafeExpreso();
        } else {
            throw new IllegalArgumentException("Tipo de bebida no disponible: " + tipo);
        }
    }
}