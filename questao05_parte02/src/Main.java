public class Main {
    public static void main(String[] args) {
        Lanchonete cg = new LanchoneteCG();
        Lanchonete jp = new LanchoneteJP();
        Lanchonete rt = new LanchoneteRT();

        Sanduiche s1 = cg.pedirSanduiche("basicoCG");
        System.out.println(s1);
        System.out.println();

        Sanduiche s2 = jp.pedirSanduiche("basicoJP");
        System.out.println(s2);
        System.out.println();

        Sanduiche s3 = rt.pedirSanduiche("basicoRT");
        System.out.println(s3);
    }
}
