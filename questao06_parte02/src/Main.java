public class Main {
    public static void main(String[] args) {
        CriadorPedido cNacional = new CriadorPedidoNacional();
        CriadorPedido cInternacional = new CriadorPedidoInternacional();

        Pedido p1 = cNacional.criar(100.0);
        Pedido p2 = cInternacional.criar(200.0);

        System.out.println(p1.getClass().getSimpleName());
        System.out.println(p2.getClass().getSimpleName());
    }
}
