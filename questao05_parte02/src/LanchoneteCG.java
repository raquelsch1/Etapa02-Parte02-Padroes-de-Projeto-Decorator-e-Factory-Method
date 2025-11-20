public class LanchoneteCG extends Lanchonete {
    @Override
    protected Sanduiche criarSanduiche(String variant) {
        if ("basicoCG".equalsIgnoreCase(variant)) {
            Sanduiche s = new Sanduiche() {{ nome = "CG - Básico"; }};
            s.pao = "Integral";
            s.queijo = "Prato";
            s.presunto = "De Frango";
            s.salada = "Sem verdura";
            return s;
        }
        return null;
    }
}
