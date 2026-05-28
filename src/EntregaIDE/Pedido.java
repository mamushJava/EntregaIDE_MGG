package EntregaIDE;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private String id;
    private String fecha;
    private String estado; 
    private Cliente cliente;
    private Repartidor repartidor;
    private List<Producto> productos;

    public Pedido(String id, Cliente cliente) {
        this.id = id;
        this.cliente = cliente;
        this.fecha = java.time.LocalDate.now().toString();
        this.estado = "pendiente";
        this.productos = new ArrayList<>();
        this.repartidor = null;
    }

    public void agregarProducto(Producto p) {
        for (Producto existente : productos) {
            if (existente.getNombre().equals(p.getNombre())) {
                System.out.println("Producto duplicado no permitido: " + p.getNombre());
                return;
            }
        }
        productos.add(p);
    }

    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.getPrecio();
        }
        return total;
    }

    public void asignarRepartidor(Repartidor r) {
        if (repartidor == null && productos.size() > 0 && r.isDisponible()) {
            this.repartidor = r;
            this.estado = "en reparto";
        } else {
            System.out.println("No se puede asignar repartidor");
        }
    }

    public void entregar() {
        if (estado.equals("en reparto")) {
            this.estado = "entregado";
        } else {
            System.out.println("No se puede entregar: pedido no está en reparto");
        }
    }

    // Getters
    public String getEstado() {
        return estado;
    }

    public List<Producto> getProductos() {
        return productos;
    }
}