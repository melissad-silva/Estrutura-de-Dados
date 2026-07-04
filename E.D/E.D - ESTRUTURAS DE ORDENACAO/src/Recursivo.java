public class Recursivo {

    /*imprimir dobro de um número até 1000 */
    public void testeRecursividadeDobro(int num){
        if(num < 1000){
            System.out.print("  " + num);
            testeRecursividadeDobro(num * 2);
        }
    }

    /*imprimir metade de um número até limite 1 */
    public void testeRecursividadeMetade(int num){
        if(num >= 1){
            System.out.print(" " + num);
            testeRecursividadeMetade(num / 2);
        }
    }

    /*contagem regressiva */
    public void testeRecursividadeContagemRegressiva(int num){
        if(num == 0){
            System.out.println(" Fim!");
            return;
        }
        System.out.print(" " + num);
        testeRecursividadeContagemRegressiva(num - 1);
    }

    /*fatorial */
    public int testeRecursividadeFatorial(int num){
        if (num == 0 || num == 1){
            return 1;
        }
        return num * testeRecursividadeFatorial(num - 1);
    }

    /*soma de dígitos */
    public int testerecursividadeSoma(int num){
        if(num == 0){
            return 0;
        }
        return (num % 10) + testerecursividadeSoma(num / 10);
    }

    /*elevar a potência */
    public int testeRecursividadePotencia(int base, int exp){
        if(exp == 0){
            return 1;
        }
        return base * testeRecursividadePotencia(base, exp - 1);
    }

}
