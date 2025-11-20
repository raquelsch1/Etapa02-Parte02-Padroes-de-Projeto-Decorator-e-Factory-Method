public class CriadorPedidoNacional extends CriadorPedido {
    @Override
    protected Pedido criarPedido(double valor) {
        return new PedidoNacional(valor);
    }
}
