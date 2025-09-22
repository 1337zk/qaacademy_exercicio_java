package easy;

import javax.swing.*;

public class Exercicio11_easy {
    public static void main(String[] args) {
        int numerodigitado = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro:"));

        for (int i = 0; i <= 99; i++) {
            numerodigitado = numerodigitado + 2;

            System.out.println("Interação " + i + " Valor: " + numerodigitado);
        }
        System.out.println("Fim das interações!!");
    }
}
