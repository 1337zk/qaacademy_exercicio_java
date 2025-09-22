package medium;

public class Exercicio04_medium {
    public static void main(String[] args) {
        int acumulador = 1;
        int limite = 1000;

        for (int i = 1; i <= 1000; i++) {

            acumulador = i * acumulador;
            System.out.println(i + " X " + acumulador + " = " + acumulador);
            if (acumulador >= limite) {
                acumulador = 1;
            }
        }

        System.out.println("Fim das multiplicações!!!");
    }
}
