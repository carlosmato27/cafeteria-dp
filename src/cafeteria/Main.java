package cafeteria;

import cafeteria.modelos.Producto;
import cafeteria.PatronFactory.BebidaFactory;
import cafeteria.PatronDecorator.ConLeche;
import cafeteria.PatronDecorator.ConCrema;
import cafeteria.PatronObserver.Pedido;
import cafeteria.PatronObserver.MonitorCocina;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTION DE PEDIDOS - CAFETERIA ===");
        
        // 1. Inicializar el monitor de la cocina (Observer)
        MonitorCocina cocina = new MonitorCocina();
        
        // 2. Crear Pedido 1: Café Americano con Leche y Crema
        Producto cafe1 = BebidaFactory.crearBebida("americano");
        cafe1 = new ConLeche(cafe1);;
        cafe1 = new ConCrema(cafe1);
        
        Pedido pedido1 = new Pedido(cafe1);
        pedido1.agregarObservador(cocina);
        
        // Mostrar flujo del primer pedido
        pedido1.mostrarResumen();
        pedido1.setEstado("En preparacion");
        pedido1.setEstado("Listo para recoger");
        
        // 3. Crear Pedido 2: Café Expreso solo con Leche
        Producto cafe2 = BebidaFactory.crearBebida("expreso");
        cafe2 = new ConLeche(cafe2);
        
        Pedido pedido2 = new Pedido(cafe2);
        pedido2.agregarObservador(cocina);
        
        // Mostrar flujo del segundo pedido
        pedido2.mostrarResumen();
        pedido2.setEstado("En preparacion");
    }
}