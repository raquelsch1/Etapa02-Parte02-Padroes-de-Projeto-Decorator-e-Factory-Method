public class ColchetesDecorator extends DecoratorNumero {

    public ColchetesDecorator(Numero numero) {
        super(numero);
    }

    @Override
    public String imprimir() {
        return "[" + numero.imprimir() + "]";
    }
}
