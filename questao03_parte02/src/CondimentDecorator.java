public abstract class CondimentDecorator extends Pizza {
    protected Pizza pizzaDecorada;

    public CondimentDecorator(Pizza pizza) {
        this.pizzaDecorada = pizza;
    }

}
