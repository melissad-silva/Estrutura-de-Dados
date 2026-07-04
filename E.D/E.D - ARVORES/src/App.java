public class App {
    public static void useArvoreBinaria(){
        ArvoreBinaria t = new ArvoreBinaria();
        /*12, 16, 25, 13, 37, 08, 11. */
        t.aloca(t.getRaiz(),12);
        t.aloca(t.getRaiz(),16);
        t.aloca(t.getRaiz(),25);
        t.aloca(t.getRaiz(),13);
        t.aloca(t.getRaiz(),37);
        t.aloca(t.getRaiz(),8);
        t.aloca(t.getRaiz(),11);

        System.out.println("In Order:\n");
        t.printInOrder(t.getRaiz());

        System.out.println("\n");
        System.out.println("Pré Order:\n");
        t.printPreOrder(t.getRaiz());

        System.out.println("\n");
        System.out.println("Pos Ordem;\n");
        t.printPosOrder(t.getRaiz());
    }

    public static void main(String[] args) {
        useArvoreBinaria();
    }
}
