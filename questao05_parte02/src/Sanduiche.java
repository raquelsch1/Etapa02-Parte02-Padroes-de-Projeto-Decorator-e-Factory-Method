import java.util.ArrayList;
import java.util.List;

public abstract class Sanduiche {
    protected String nome;
    protected String pao;
    protected String queijo;
    protected String presunto;
    protected String salada;
    protected List<String> extras = new ArrayList<>();

    public void preparar() {
        System.out.println("Preparando: " + nome);
        System.out.println(" - Pão: " + pao);
        System.out.println(" - Queijo: " + queijo);
        System.out.println(" - Presunto: " + presunto);
        System.out.println(" - Salada: " + salada);
        if (!extras.isEmpty()) {
            System.out.println(" - Extras: " + extras);
        }
    }

    public void tostar() {
        System.out.println("Tostando o sanduíche...");
    }

    public void embalar() {
        System.out.println("Embalando o sanduíche.");
    }

    @Override
    public String toString() {
        return "sanduiche{" +
                "nome='" + nome + '\'' +
                ", pao='" + pao + '\'' +
                ", queijo='" + queijo + '\'' +
                ", presunto='" + presunto + '\'' +
                ", salada='" + salada + '\'' +
                ", extras=" + extras +
                '}';
    }
}
