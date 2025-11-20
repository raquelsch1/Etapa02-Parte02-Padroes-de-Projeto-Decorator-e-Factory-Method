import java.text.DecimalFormat;

public class Main {
    public static void main(String[] args) {
        DecimalFormat df = new DecimalFormat("#0.0");

        Pizzaiolo pizzaiolo = new Pizzaiolo();

        // Mozzarella base
        Pizza mozBase = pizzaiolo.criarMozzarella();
        // Mozzarella, Tomato
        Pizza mozTomato = new TomatoDecorator(pizzaiolo.criarMozzarella());
        // Mozzarella, Tomato, CreamCheeseEdge
        Pizza mozTomatoCream = new CreamCheeseEdgeDecorator(mozTomato);

        // Pepperoni base
        Pizza pepBase = pizzaiolo.criarPepperoni();
        // Pepperoni, Oregano, Bacon
        Pizza pepOregBacon = new BaconDecorator(new OreganoDecorator(pizzaiolo.criarPepperoni()));
        // Pepperoni, Oregano, Bacon, Tomato
        Pizza pepOregBaconTom = new TomatoDecorator(pepOregBacon);

        System.out.println("Pizza --- Valor");
        System.out.println(mozBase.getDescricao() + " --- " + df.format(mozBase.custo()));
        System.out.println(mozTomato.getDescricao() + " --- " + df.format(mozTomato.custo()));
        System.out.println(mozTomatoCream.getDescricao() + " --- " + df.format(mozTomatoCream.custo()));
        System.out.println(pepBase.getDescricao() + " --- " + df.format(pepBase.custo()));
        System.out.println(pepOregBacon.getDescricao() + " --- " + df.format(pepOregBacon.custo()));
        System.out.println(pepOregBaconTom.getDescricao() + " --- " + df.format(pepOregBaconTom.custo()));
    }
}
