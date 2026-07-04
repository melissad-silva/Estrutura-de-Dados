public class ListaDupla {

    public Nodo head; //primeiro
    public Nodo tail; //ultimo

    public void criaListaDupla(){
        head = null;
        tail = null;
    }

    public void removeInicio(){
        if(head != null){
            head = head.getProx();
        }
    }

    public void removeFim(){
        if(tail != null){
            tail = tail.getAnt();
            tail.setProx(null);
        }
    }

    // inserir no início da lista
    public void insertHead(int valor){
        Nodo novo = new Nodo();
        novo.setValor(valor);

        // lista vazia
        if (head == null){
            head = novo;
            tail = novo;
        } else {
            novo.setProx(head);
            head.setAnt(novo);
            head = novo;
        }
    }

    // inserir no final da lista
    public void insertTail(int valor){
        Nodo novo = new Nodo();
        novo.setValor(valor);

        // lista vazia
        if(tail == null){
            head = novo;
            tail = novo;
        } else {
            tail.setProx(novo);
            novo.setAnt(tail);
            tail = novo;
        }
    }

    // desafio : inserir de forma ordenada no meio
    public void insertOrdenadoMeio(int valor){
        Nodo novo = new Nodo();
        novo.setValor(valor);
        // lista vazia
        if(head == null){
            head = novo;
            tail = novo;        
        } else {
            if(novo.getValor() < head.getValor()) { // inserir no início se o valor for menor que o primeiro nodo
                insertHead(valor);
            } else if (novo.getValor() > tail.getValor()){ // inserir no final se o valor for maior que o último nodo
                insertTail(valor);
            } else {
                // inserir no meio
                // auxiliar recebe o primeiro nodo
                Nodo aux = head;
                // enquanto o próximo nodo for diferente de null e o valor do próximo nodo for menor que o valor do nodo novo
                while(aux.getProx() != null && novo.getValor() > aux.getProx().getValor()){
                    aux = aux.getProx();
                }
                novo.setProx(aux.getProx()); // o próximo nodo do novo recebe o próximo nodo do auxiliar
                aux.getProx().setAnt(novo); // o próximo nodo do auxiliar recebe o novo como anterior
                aux.setProx(novo); // o próximo nodo do auxiliar recebe o novo 
                novo.setAnt(aux); // o novo recebe o auxiliar como anterior
            }
        }
    }

    public Nodo buscaNodo(int i){ //método que busca um nodo com o valor i na lista

        for (Nodo n = head; n != null; n = n.getProx()) { // percorre a lista Nodo 
            if (n.getValor() == i) {
                return n;
            }
        }
        return null;
    }

    public void localizaValor(int i){ //método que busca por valor
        Nodo n = buscaNodo(i);
        if(n != null){
            System.out.println("\nValor encontrado: " + n.getValor());
        } else {
            System.out.println("\nValor não encontrado: " + i);
        }
    }

    public void removerValor(int i){
        Nodo anterior = null;
        Nodo purge = head;
        if (buscaNodo(i) == null) {
            System.out.println(i + " não encontrado na lista.");
        } else {
            while (purge != null && i != purge.getValor()) { 
                anterior = purge;
                purge = purge.getProx();
            }
            if (anterior == null) {
                removeInicio();
            } else {
                anterior.setProx(purge.getProx());
            }
        }
    }

    public void print(){
        for(Nodo n = head; n != null; n = n.getProx()){
            System.out.print(n.getValor() + "  ->  ");
        }
        System.out.print("NULL");
    }

    public void printRecursivo(){
        printRecursivo(head);
    }

    private void printRecursivo(Nodo n){
        if(n != null){
            System.out.println(n.getValor());
            printRecursivo(n.getProx());
        }
    }
}
