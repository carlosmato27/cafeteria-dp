package cafeteria.PatronObserver;

public class MonitorCocina implements Observador {
    @Override
    public void actualizar(int idPedido, String nuevoEstado) {
        System.out.println("[MONITOR COCINA] !Atencion! El Pedido #" + idPedido + " cambio su estado a: " + nuevoEstado);
    }
}