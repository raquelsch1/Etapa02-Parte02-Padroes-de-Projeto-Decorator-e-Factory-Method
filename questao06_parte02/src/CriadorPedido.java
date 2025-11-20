public abstract class CriadorPedido {
    protected abstract Pedido criarPedido(double valor);

    public Pedido criar(double valor) {
        return criarPedido(valor);
    }
}
