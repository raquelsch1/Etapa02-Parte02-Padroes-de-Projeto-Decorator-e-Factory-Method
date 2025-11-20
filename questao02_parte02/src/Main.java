public class Main {
    public static void main(String[] args) {

        Numero n1 = new NumeroUm();
        System.out.println(n1.imprimir());

        Numero n2 = new ParentesesDecorator(new NumeroUm());
        System.out.println(n2.imprimir());

        Numero n3 = new ColchetesDecorator(new ParentesesDecorator(new NumeroUm()));
        System.out.println(n3.imprimir());

        Numero n4 = new ChavesDecorator(new ColchetesDecorator(new ParentesesDecorator(new NumeroUm())));
        System.out.println(n4.imprimir());
    }
}
