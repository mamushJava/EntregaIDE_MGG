package EntregaIDE;

public class main {
    public static void main(String[] args) {
        Cliente c1 = new Cliente("Ana", "ana@mail.com", "666111222");
        Repartidor r1 = new Repartidor("Carlos", "carlos@mail.com", "666333444", "Centro");

        Pedido p1 = c1.crearPedido("P001");

        Producto pizza = new Producto("Pizza", 10.5, "comida");
        Producto cola = new Producto("Cola", 2.0, "bebida");

        p1.agregarProducto(pizza);
        p1.agregarProducto(cola);
        p1.agregarProducto(pizza);

        System.out.println("Total: " + p1.calcularTotal());

        r1.asignarPedido(p1);
        r1.entregarPedido(p1);
    }
}