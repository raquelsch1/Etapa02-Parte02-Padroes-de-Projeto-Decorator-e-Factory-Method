public class LanchoneteRT extends Lanchonete {
    @Override
    protected Sanduiche criarSanduiche(String variant) {
        if ("basicoRT".equalsIgnoreCase(variant)) {
            Sanduiche s = new Sanduiche() {{ nome = "RT - Básico"; }};
            s.pao = "Bola";
            s.queijo = "Cheddar";
            s.presunto = "De Peru";
            s.salada = "Sem verdura";
            return s;
        }
        return null;
    }
}
