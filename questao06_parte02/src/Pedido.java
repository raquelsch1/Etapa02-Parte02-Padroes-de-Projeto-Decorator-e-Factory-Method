public interface Pedido {
    double calcularImposto();
    double calcularFrete();
    boolean processarPagamento();
}
