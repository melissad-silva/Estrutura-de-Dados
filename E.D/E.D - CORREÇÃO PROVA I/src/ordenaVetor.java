public class ordenaVetor {

    //private int v[];

    public void ordenaMeuVetor(int v[]){

        //descrever como seria a lógica de ordenar o vetor 
        for(int i = 0; i < v.length - 1; i++){
            int menor = i;
            for (int j = i + 1; j < v.length; j++) {
                if (v[j] < v[menor]) {
                    menor = j;
                }
            }
            int aux = v[i];
            v[i] = v[menor];
            v[menor] = aux;
        }
    }

    public void imprimeMeuVetor(int v[]){

        //descrever como seria a lógica de imprimir o vetor
        for(int i=0; i<v.length; i++){
            System.out.print(v[i] + " ");
        }        

    }

    public void somaMeuVetor(int v[]){

        //descrever como seria a lógica de somar o vetor     
        int soma = 0;
        for(int i=0; i<v.length; i++){
            soma += v[i];
        }      
        System.out.println("\nSoma: " + soma);

    }

}