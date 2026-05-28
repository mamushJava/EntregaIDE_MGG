package EntregaIDE;

import java.util.ArrayList;
import java.util.List;

public class Cliente extends Usuario {
    private List<Pedido> pedidos;

    public Cliente(String nombre, String email, String telefono) {
        super(nombre, email, telefono);
        this.pedidos = new ArrayList<>();
    }

    public Pedido crearPedido(String id) {
        Pedido nuevo = new Pedido(id, this);
        pedidos.add(nuevo);
        return nuevo;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }
}