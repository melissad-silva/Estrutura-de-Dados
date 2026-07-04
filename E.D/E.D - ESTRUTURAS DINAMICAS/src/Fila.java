public class Fila {
    Nodo head;
    Nodo tail;

    public void criaFila(){
        tail = null;
        head = null;
    }

    public void enqueue(int valor){ // enfileira
        Nodo novo = new Nodo();
        novo.setValor(valor);
        if(tail == null){
            head = novo;
            tail = novo;
        } else{
            tail.setProx(novo);
            tail = novo;
        }
        System.out.println("Valor " + valor + " adicionado na fila!");
    }

    public void dequeue(){ // desenfileira
        if (head == null) {
            System.out.println("Fila Vazia!!!");
        } else{
            head  = head.getProx();
        }
        System.out.println("\nValor " + head.getValor() + " agora é o primeiro da fila!");
    }

    public void print(Nodo atual){
        if(atual != null){
            System.out.print(atual.getValor() + "  ->  ");
            print(atual.getProx());
        } else {
            System.out.print("NULL");
        }
    }

    public Nodo getHead(){
        return head;
    }

    public Nodo getTail(){
        return tail;
    }

}
