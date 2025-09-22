package medium;

import javax.swing.*;

public class Exercicio06_medium {
    public static void main(String[] args) {
        int numeroDigitado = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro:"));
        int fatorial = 1;

        if (numeroDigitado == 0) {
            System.out.println("O fator é  0 igual a 1.");
        } else {
            for (int i = numeroDigitado; i > 1; i--) {
                fatorial *= i;
            }
            System.out.println("O fator do " + numeroDigitado + " é: " + fatorial);
        }
    }
}

