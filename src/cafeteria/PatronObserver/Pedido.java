package cafeteria.PatronObserver;

import cafeteria.modelos.Producto;

// El Sujeto observado. Maneja arreglos primitivos sin colecciones dinámicas
public class Pedido {
    private static int contadorId = 1;
    private int idPedido;
    private Producto productoFinal;
    private String estado;
    
    // Gestión manual de observadores (arreglo fijo)
    private Observador[] observadores;
    private int cantidadObservadores;
    
    public Pedido(Producto productoFinal) {
        this.idPedido = contadorId++;
        this.productoFinal = productoFinal;
        this.estado = "Pendiente";
        this.observadores = new Observador[10]; // Límite máximo de 10 observadores
        this.cantidadObservadores = 0;
    }
    
    public void agregarObservador(Observador observador) {
        if (cantidadObservadores < observadores.length) {
            observadores[cantidadObservadores] = observador;
            cantidadObservadores++;
        }
    }
    
    public void setEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        notificarObservadores();
    }
    
    private void notificarObservadores() {
        for (int i = 0; i < cantidadObservadores; i++) {
            observadores[i].actualizar(idPedido, estado);
        }
    }
    
    public void mostrarResumen() {
        System.out.println("----------------------------------------");
        System.out.println("Detalle del Pedido #" + idPedido);
        System.out.println("Producto: " + productoFinal.getDescripcion());
        System.out.println("Total a pagar: S/ " + String.format("%.2f", productoFinal.getPrecio()));
        System.out.println("Estado actual: " + estado);
        System.out.println("----------------------------------------");
    }
}