public class ChavesDecorator extends DecoratorNumero {

    public ChavesDecorator(Numero numero) {
        super(numero);
    }

    @Override
    public String imprimir() {
        return "{" + numero.imprimir() + "}";
    }
}
