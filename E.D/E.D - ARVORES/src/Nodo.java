public class Nodo {
    private int info;  // informa��o em inteiro
    private char id;   // identificador (opcional)
    private Nodo esq;  // sub-arvore esquerda (menores)
    private Nodo dir;  // sub-arvore direita (maiores)

    public char getId() {
        return id;
    }

    public void setId(char id) {
        this.id = id;
    }

    public int getInfo() {
        return info;
    }

    public void setInfo(int info) {
        this.info = info;
    }

    public Nodo getDir() {
        return dir;
    }

    public Nodo getEsq() {
        return esq;
    }

    public void setDir(Nodo dir) {
        this.dir = dir;
    }

    public void setEsq(Nodo esq) {
        this.esq = esq;
    }
}