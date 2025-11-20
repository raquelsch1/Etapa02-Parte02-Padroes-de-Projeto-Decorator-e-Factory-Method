public class BaconDecorator extends CondimentDecorator {

    public BaconDecorator(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescricao() {
        return pizzaDecorada.getDescricao() + ", Bacon";
    }

    @Override
    public double custo() {
        return pizzaDecorada.custo() + 0.80;
    }
}
