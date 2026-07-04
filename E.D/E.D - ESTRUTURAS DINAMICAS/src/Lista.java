public class Lista {

    public Nodo head; //primeiro
    public Nodo tail; //ultimo

    public void criaLista(){
        head = null;
        tail = null;
    }

    public void removeInicio(){
        if(head != null){
            head = head.getProx();
        }
    }

    public void addInicio(int i){
        Nodo novo = new Nodo();
        novo.setValor(i);
        novo.setProx(head);
        head = novo;
        
    }

    public void addFim(int i){
        Nodo novo = new Nodo();
        novo.setValor(i);
        if(head == null){
            head = novo;
            tail = novo;
        } else {
            tail.setProx(novo);
            tail = novo;
        }
    }

    public void addOrdenado(int i){
        Nodo novo = new Nodo();
        // novo recebe o valor a ser adicionado
        novo.setValor(i);
        // se a lista estiver vazia, o novo nodo é o primeiro e o último 
        if(head == null){ 
            head = novo;
            tail = novo;
        // se o valor do novo nodo for menor que o valor do primeiro nodo, o novo nodo é o primeiro (addInicio)
        } else {
            if(novo.getValor() < head.getValor()){
                addInicio(i);
            // se o valor do novo nodo for maior que o valor do último nodo, o novo nodo é o último (addFim)
            } else if(novo.getValor() > tail.getValor()){
                addFim(i);
            // se o valor do novo nodo for maior que o valor do primeiro nodo e menor que o valor do último nodo, o novo nodo é adicionado no meio da lista
            } else {
                // o auxiliar recebe o primeiro nodo
                Nodo aux = head;
                // enquanto o próximo nodo for diferente de null e o valor do próximo nodo for menor que o valor do novo nodo, o auxiliar recebe o próximo nodo
                while(aux.getProx() != null && novo.getValor() > aux.getProx().getValor()){
                    aux = aux.getProx();
                }
                // o próximo nodo do novo nodo recebe o próximo nodo do auxiliar e o próximo nodo do auxiliar recebe o novo nodo
                novo.setProx(aux.getProx());
                // o próximo nodo do auxiliar recebe o novo nodo
                aux.setProx(novo);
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

    public void printRecursivoInverso(){
        printRecursivoInverso(head);
    }

    private void printRecursivoInverso(Nodo n){
        if(n != null){
            printRecursivoInverso(n.getProx());
            System.out.println(n.getValor());
        }
    }

}