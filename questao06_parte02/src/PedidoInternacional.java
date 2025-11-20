public class PedidoInternacional implements Pedido {
    private double valor;
    public PedidoInternacional(double valor) { this.valor = valor; }

    @Override
    public double calcularImposto() { return valor * 0.25; }

    @Override
    public double calcularFrete() { return 50.0; }

    @Override
    public boolean processarPagamento() { return true; }
}
