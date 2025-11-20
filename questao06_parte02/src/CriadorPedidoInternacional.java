public class CriadorPedidoInternacional extends CriadorPedido {
    @Override
    protected Pedido criarPedido(double valor) {
        return new PedidoInternacional(valor);
    }
}
