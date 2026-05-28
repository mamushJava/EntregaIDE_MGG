package EntregaIDE;

public class Repartidor extends Usuario {
    private String zonaReparto;
    private boolean disponible;

    public Repartidor(String nombre, String email, String telefono, String zonaReparto) {
        super(nombre, email, telefono);
        this.zonaReparto = zonaReparto;
        this.disponible = true;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public void asignarPedido(Pedido pedido) {
        if (disponible && pedido.getProductos().size() > 0) {
            pedido.asignarRepartidor(this);
            disponible = false;
        } else {
            System.out.println("No se puede asignar: repartidor no disponible o pedido vacío");
        }
    }

    public void entregarPedido(Pedido pedido) {
        if (pedido.getEstado().equals("en reparto")) {
            pedido.entregar();
            disponible = true;
        } else {
            System.out.println("El pedido no está en reparto");
        }
    }
}