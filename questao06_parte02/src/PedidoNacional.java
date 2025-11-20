public class PedidoNacional implements Pedido {
    private double valor;
    public PedidoNacional(double valor) { this.valor = valor; }

    @Override
    public double calcularImposto() { return valor * 0.10; }

    @Override
    public double calcularFrete() { return 10.0; }

    @Override
    public boolean processarPagamento() { return true; }
}
