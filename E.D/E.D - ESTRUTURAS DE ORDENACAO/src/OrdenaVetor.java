
import java.util.Random;

public class OrdenaVetor {

    private int vetor[];
    public Random aleatorio = new Random(); //obj para gerar numeros aleatorios
    public int tamanho;

    public boolean estaOrdenado() {
        boolean status = true;

        for (int i = 0; i < vetor.length - 1; i++) {
            if (vetor[i] > vetor[i + 1]) {
                status = false;
                break;
            }
        }
        return status;
    }

    public void shellSort(int n){
        for (int distancia = n/2; distancia > 0; distancia /= 2) {
            for (int i = distancia; i < n; i++) {
                int temp = vetor[i];
                int j;
                for (j = i; j >= distancia && vetor[j - distancia] > temp; j -= distancia) {
                    vetor[j] = vetor[j - distancia];
                }
                vetor[j] = temp;
            }
        }
    }

    public void quickSort(){
        quickSort(0, vetor.length - 1);
    }

    private void quickSort(int inicio, int fim){
        if(inicio < fim){
            int pivoIndex = particionar(inicio, fim);
            quickSort(inicio, pivoIndex - 1);
            quickSort(pivoIndex + 1, fim);
        }
    }

    private int particionar(int inicio, int fim){
        int pivo = vetor[fim];
        int i = inicio - 1;

        for (int j = inicio; j < fim; j++) {
            if (vetor[j] <= pivo) {
                i++;
                //troca vetor[i] e vetor[j]
                int aux = vetor[i];
                vetor[i] = vetor[j];
                vetor[j] = aux;
            }
        }
        // coloca o pivo na posição correta
        int aux = vetor[i + 1];
        vetor[i + 1] = vetor[fim];
        vetor[fim] = aux;
        return i + 1;
    }

    public  long gerarEOrdenar (int tamanho){

        long inicio = System.nanoTime();
        inicializaVetorAleatorio(tamanho);

        //bubbleSort();
        //selectionSort();
        //insertSort();
        //selectSortSubit();
        //quickSort();
        shellSort(tamanho);
        //bogoSortShuffle();
        /*System.out.println("\nImprime recursivo:");
        imprimeRecursivo(0);
        System.out.println("\nImprime recursivo decrescente:");
        imprimeRecursivoDecrescente(0);*/
        //imprimeMeuVetor();

        long fim = System.nanoTime();
        return fim - inicio; //tempo em nanosegundos
    }

    public void inicializaVetorAleatorio(int n){

        this.vetor = new int[n];
        for (int i = 0; i < vetor.length; i++){
            vetor[i] = aleatorio.nextInt(89) + 10;
        }

        tamanho = n;
    }

    public void bubbleDumySort() {

        for (int i = 0; i < vetor.length; i++) {
            for (int j = 1; j < vetor.length; j++) {
                if (vetor[i] < vetor[j]) {
                    int aux = vetor[i];
                    vetor[i] = vetor[j];
                    vetor[j] = aux;
                }
            }
        }
    }

    public void bubbleSort() {

        for (int i = 0; i < vetor.length -1; i++) {
            for (int j = 1; j < (vetor.length - i); j++) {
                if (vetor[j] < vetor[j - 1]) {
                    int aux = vetor[j-1];
                    vetor[j-1] = vetor[j];
                    vetor[j] = aux;
                }
            }
        }
    }
    
    public void selectSortSubit() {

        for (int i = 0; i < vetor.length - 1; i++) {
            for (int j = i + 1; j < vetor.length; j++) {
                if (vetor[i] > vetor[j]) {
                    int aux = vetor[i];
                    vetor[i] = vetor[j];
                    vetor[j] = aux;
                }
            }
        }
    }

    public void selectionSort(){
        int i, j;
        for(i = 0; i < vetor.length - 1; i++){
            int menor = i;
            for (j = i + 1; j < vetor.length; j++) {
                if (vetor[j] < vetor[menor]) {
                    menor = j;
                }
            }
            int aux = vetor[i];
            vetor[i] = vetor[menor];
            vetor[menor] = aux;
        }
    }

    public void insertSort(){
        for(int i = 1; i < vetor.length; i++){
            for(int j = i; j > 0; j--){
                if(vetor[j] < vetor[j-1]){
                    int aux  = vetor[j-1];
                    vetor[j-1] = vetor[j];
                    vetor[j] = aux;
                }
            }
        }
    }

    public void bogoSort(){
        int vo[], j;
        vo = new int[tamanho];
        boolean semInserir;

        while (!estaOrdenado()) {
            for(int i = 0; i < vetor.length; i++){
                //colocar aleatoriamente no vetor destino
                semInserir = true;
                while(semInserir){
                    j = aleatorio.nextInt(vetor.length - 1);
                    if(vo[j] == 0){
                        vo[j] = vetor[i];
                        semInserir = false;
                    }
                }
            }
        }

    }

    public void bogoSortShuffle(){
        int cont = 0;
        while(!estaOrdenado()){
            cont ++;
            for (int i = 0; i < vetor.length; i++) {
                int j = aleatorio.nextInt(vetor.length);
                int aux = vetor[i];
                vetor[i] = vetor[j];
                vetor[j] = aux;
            }
        }
        System.out.println("\nNúmeros de embaralhamentos: " + cont);
    } 

    

    public void somaMeuVetor(){
        int soma = 0;
        for (int i = 0; i < vetor.length; i++){
            soma = soma + vetor[i];
        }
        System.out.println("\nSoma dos valores: " + soma);
    }

    public void imprimeMeuVetor() {

        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i] + " ");
        }
    }

    public void imprimeRecursivo(int i){
        System.out.print(vetor[i] + " ");
        if (i < tamanho - 1) {
            imprimeRecursivo(i + 1);
        }
    }

    public void imprimeRecursivoDecrescente(int i){
        if (i < tamanho) {
            imprimeRecursivoDecrescente(i + 1);
            System.out.print(vetor[i] + " ");
        }
    }

    public int[] getVetor() {
        return vetor;
    }

    public void setVetor(int[] vetor) {
        this.vetor = vetor;
    }
}
