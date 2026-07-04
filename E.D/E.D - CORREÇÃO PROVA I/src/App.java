public class App {

    public static ordenaVetor meuVetor;

    public static void main(String[] args) throws Exception {

        meuVetor = new ordenaVetor();

        int v[] = {32,21,13,44,19,85};

        System.out.println("Vetor original:");

        meuVetor.imprimeMeuVetor(v);

        System.out.println("\nVetor ordenado:");

        meuVetor.ordenaMeuVetor(v);

        meuVetor.imprimeMeuVetor(v);

        meuVetor.somaMeuVetor(v);

    }

}



