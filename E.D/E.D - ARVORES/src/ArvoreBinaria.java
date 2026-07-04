public class ArvoreBinaria {
    private Nodo raiz;

    public void ArvoreBinaria(){
        raiz = new Nodo();
    }

    public Nodo getRaiz() {
        return raiz;
    }

    public void setRaiz(Nodo raiz) {
        this.raiz = raiz;
    }


    public Nodo alocaNodo(int i){
        Nodo novo = new Nodo();
        novo.setInfo(i);
        return novo;
    }

    public void aloca(Nodo n, int info) {
        if (raiz == null)
            setRaiz(alocaNodo(info));
        else if (n != null) {
            if (info < n.getInfo() ) {
                if (n.getEsq() != null)
                    aloca(n.getEsq(), info);
                else n.setEsq(alocaNodo(info));
            } else {
                if (n.getDir() != null)
                    aloca(n.getDir(), info);
                else n.setDir(alocaNodo(info));
            }
        }
    }

    /*Ajuste a impressão para que utilize a notação de impressão utilizando parênteses. */

    public void printInOrder(Nodo n){
        if (n!=null){
            /*printInOrder(n.getEsq());
            System.out.print(n.getInfo()+" ");
            printInOrder(n.getDir());*/
            System.out.print("(");
            printInOrder(n.getEsq());
            System.out.print(n.getInfo());
            printInOrder(n.getDir());
            System.out.print(")");

        }
    }

    public void printPreOrder(Nodo n){
        if (n!=null){
            
            /*System.out.print(n.getInfo()+" ");
            printPreOrder(n.getEsq());
            printPreOrder(n.getDir()); */
            System.out.print("(");
            System.out.print(n.getInfo());
            printPreOrder(n.getEsq());
            printPreOrder(n.getDir());
            System.out.print(")");
        }
    }

    public void printPosOrder(Nodo n){
        if (n!=null){
            System.out.print("(");
            printPosOrder(n.getEsq());
            printPosOrder(n.getDir());
            System.out.print(n.getInfo());
            System.out.print(")");
        }
    }
}