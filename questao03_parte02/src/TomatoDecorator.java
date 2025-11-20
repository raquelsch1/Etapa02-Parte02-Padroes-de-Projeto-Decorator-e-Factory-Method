public class TomatoDecorator extends CondimentDecorator {

    public TomatoDecorator(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescricao() {
        return pizzaDecorada.getDescricao() + ", Tomato";
    }

    @Override
    public double custo() {
        return pizzaDecorada.custo() + 0.10;
    }
}
