public class ParentesesDecorator extends DecoratorNumero{

    public ParentesesDecorator(Numero numero) {
        super(numero);
    }

    @Override
    public String imprimir() {
        return "(" + numero.imprimir() + ")";
    }
}
