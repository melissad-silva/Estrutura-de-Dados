public class Pilha {

    public Nodo top;

    public void criaPilha(){
        top = null;
    }

    public void push(int i){ //empilha, o push é sempre no topo
        Nodo novo = new Nodo();
        novo.setValor(i);
        novo.setProx(top);
        top = novo;
    }

    public void pop(){ // desempilha, o pop tira do topo
        if(top != null){
            top = top.getProx();
        } else {
            System.out.println("Pilha vazia!");
        }
    }

    public void print(){
        for(Nodo n = top; n != null; n = n.getProx()){
            System.out.println(n.getValor());
        }
    }

    public void printRecursivo(){
        printRecursivo(top);
    }

    private void printRecursivo(Nodo n){
        if(n != null){
            System.out.println(n.getValor());
            printRecursivo(n.getProx());
        }
    }

    public void printRecursivoInverso(){
        printRecursivoInverso(top);
    }

    private void printRecursivoInverso(Nodo n){
        if(n != null){
            printRecursivoInverso(n.getProx());
            System.out.println(n.getValor());
        }
    }

}