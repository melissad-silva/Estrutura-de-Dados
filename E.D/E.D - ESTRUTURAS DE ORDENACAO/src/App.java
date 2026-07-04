import java.util.Scanner;

public class App {

    public static Scanner input;

    public static void main(String[] args) throws Exception {
        input = new Scanner(System.in);
        //recursividade();
        ordenadores();
    }

    public static void recursividade() {
        Recursivo meuRecursivo = new Recursivo();

        //System.out.println("\nTeste de recursividade: "); /*para testar as funções recursivas dobro, metade, contagem, fatrial e soma */
        //meuRecursivo.testeRecursividadeDobro(input.nextInt());
        //meuRecursivo.testeRecursividadeMetade(input.nextInt());
        //meuRecursivo.testeRecursividadeContagemRegressiva(input.nextInt());
        //System.out.println("Resultado Fatorial: " + meuRecursivo.testeRecursividadeFatorial(input.nextInt()));
        //System.out.println("Resultado Soma dos digitos: " + meuRecursivo.testerecursividadeSoma(input.nextInt()));

        System.out.print("Digite a base: ");
        int base = input.nextInt();
        System.out.print("Digite o expoente: ");
        int expoente = input.nextInt();
        System.out.println("Resultado Potencia: " + meuRecursivo.testeRecursividadePotencia(base, expoente));
    }

    public static void ordenadores() {
        OrdenaVetor meuVetor = new OrdenaVetor();
        long tempo;

        System.out.println("\nQual o tamanho do Vetor? ");
        tempo = meuVetor.gerarEOrdenar(input.nextInt());
        //meuVetor.imprimeMeuVetor();
        System.out.println("\nTempo em nanoSeg: " + tempo);
        System.out.println("\nTempo em miliSeg: " + (tempo / 1000000.0));
        System.out.println("\nTempo em Seg: " + (tempo / 1000000000.0));
        System.out.println("\nO vetor esta ordenado? " + meuVetor.estaOrdenado());
    }
}
