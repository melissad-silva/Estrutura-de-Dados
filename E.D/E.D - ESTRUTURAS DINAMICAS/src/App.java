
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        //Fila();
        //ListaSimples();
        ListaDupla();
    }

    public static void ListaSimples(){

        Lista objLista = new Lista();
        System.out.println("*** Lista Encadeada ***");

        objLista.criaLista();

        // menu
        System.out.println("\nValores: [30 - 47 - 13 - 28]");
        System.out.println("1 - Add no inicio");
        System.out.println("2 - Add no fim");
        System.out.println("3 - Add ordenado");
        System.out.println("4 - Achar um valor e remover um valor");
        System.out.print("> ");
        Scanner sc = new Scanner(System.in);
        int opcao = sc.nextInt();

        switch (opcao) {
            case 1:
                // add na lista inicio
                objLista.addInicio(30);
                objLista.addInicio(47);
                objLista.addInicio(13);
                objLista.addInicio(28);
                objLista.print();
                break;
            case 2:
                // add no fim da lista
                objLista.addFim(30);
                objLista.addFim(47);
                objLista.addFim(13);
                objLista.addFim(28);
                objLista.print();
                break;
            case 4:
                // achar um valor e remover um valor
                objLista.addInicio(30);
                objLista.addInicio(47);
                objLista.addInicio(13);
                objLista.addInicio(28);
                objLista.print();
                Scanner sc2 = new Scanner(System.in);
                System.out.print("\nDigite um valor para localizar: ");
                int valor = sc2.nextInt();
                objLista.localizaValor(valor); 
                System.out.println("\n--------------------------------\n");
                Scanner sc3 = new Scanner(System.in);
                System.out.print("\nDigite um valor para remover: ");
                int valorRemover = sc3.nextInt();
                objLista.removerValor(valorRemover);
                objLista.print();

                break;
            default:
                // add ordenado
                objLista.addOrdenado(30);
                objLista.addOrdenado(47);
                objLista.addOrdenado(13);
                objLista.addOrdenado(28);
                objLista.print();
                break;
        }

        /*System.out.println("*** Lista Encadeada Recursiva ***");
        objLista.printRecursivo();
        System.out.println("*** Lista Encadeada Recursiva Inversa ***");
        objLista.printRecursivoInverso();*/

    }

    public static void Pilha(){

        Pilha objPilha = new Pilha();
        System.out.println("*** Pilha ***");

        // add na pilha
        objPilha.criaPilha();
        objPilha.push(30);
        objPilha.push(17);
        objPilha.push(13);
        objPilha.push(22);

        // retirando do top da lista
        /*objPilha.pop(); //tira 22
        objPilha.pop(); // tira 13
        objPilha.pop(); // tira 17
        objPilha.pop(); // tira 30
        objPilha.pop(); // teste (lista vazia)*/

        objPilha.print();

    }

    public static void Fila(){


        Fila objFila = new Fila();
        System.out.println("*** Fila ***");

        // add na fila
        objFila.enqueue(30);
        objFila.enqueue(17);
        objFila.enqueue(13);
        objFila.enqueue(22);
        objFila.print(objFila.getHead());


        // retirando da  fila
        objFila.dequeue(); //tira 30

        System.out.println("*** Fila depois do Dequeue ***");
        objFila.print(objFila.getHead());

    }

    public static void ListaDupla(){
        ListaDupla objListaDupla = new ListaDupla();
        System.out.println("*** Lista Dupla ***");
        System.out.println("\nInserir de forma ordenada no meio:");
        objListaDupla.insertOrdenadoMeio(22);
        objListaDupla.insertOrdenadoMeio(33);
        objListaDupla.insertOrdenadoMeio(11);
        objListaDupla.insertOrdenadoMeio(25);
        objListaDupla.insertOrdenadoMeio(45);
        objListaDupla.insertOrdenadoMeio(40);
        objListaDupla.print();
        System.out.println("\n--------------------------------\n");
        System.out.print("\nDigite um valor para remover, de preferência [22 11 45 24]: ");
        Scanner sc = new Scanner(System.in);
        int valorRemover = sc.nextInt();
        objListaDupla.removerValor(valorRemover);
        objListaDupla.print();

    }
}
