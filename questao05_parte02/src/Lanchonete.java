public abstract class Lanchonete {
    protected abstract Sanduiche criarSanduiche(String variant);

    public Sanduiche pedirSanduiche(String variant) {
        Sanduiche s = criarSanduiche(variant);
        if (s == null) {
            System.out.println("Variante não disponível: " + variant);
            return null;
        }
        s.preparar();
        s.tostar();
        s.embalar();
        return s;
    }
}
