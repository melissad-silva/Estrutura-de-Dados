public class Nodo {
    
    private int valor;
    private Nodo prox;
    private Nodo ant;

    public int getValor() {
        return valor;
    }
    public void setValor(int valor) {
        this.valor = valor;
    }
    public Nodo getProx() {
        return prox;
    }
    public Nodo getAnt() {
        return ant;
    }
    public void setProx(Nodo prox) {
        this.prox = prox;
    }

    public void setAnt(Nodo ant) {
        this.ant = ant;
    }

    
}