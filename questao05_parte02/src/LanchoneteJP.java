public class LanchoneteJP extends Lanchonete {
    @Override
    protected Sanduiche criarSanduiche(String variant) {
        if ("basicoJP".equalsIgnoreCase(variant)) {
            Sanduiche s = new Sanduiche() {{ nome = "JP - Básico"; }};
            s.pao = "Francês";
            s.queijo = "Mussarela";
            s.presunto = "De Frango";
            s.salada = "Com verdura";
            return s;
        }
        return null;
    }
}
