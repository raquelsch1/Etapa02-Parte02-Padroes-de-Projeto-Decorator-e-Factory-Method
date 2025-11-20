public abstract class DecoratorNumero implements Numero {
    protected Numero numero;

    public DecoratorNumero(Numero numero) {
        this.numero = numero;
    }
}
