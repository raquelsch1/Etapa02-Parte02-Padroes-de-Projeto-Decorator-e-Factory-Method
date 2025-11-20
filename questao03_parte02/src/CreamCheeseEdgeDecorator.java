public class CreamCheeseEdgeDecorator extends CondimentDecorator {

    public CreamCheeseEdgeDecorator(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescricao() {
        return pizzaDecorada.getDescricao() + ", CreamCheeseEdge";
    }

    @Override
    public double custo() {
        return pizzaDecorada.custo() + 1.20;
    }
}
