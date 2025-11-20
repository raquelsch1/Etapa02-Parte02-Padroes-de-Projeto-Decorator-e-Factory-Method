public class OreganoDecorator extends CondimentDecorator {

    public OreganoDecorator(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescricao() {
        return pizzaDecorada.getDescricao() + ", Oregano";
    }

    @Override
    public double custo() {
        return pizzaDecorada.custo() + 0.50;
    }
}
