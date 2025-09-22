package easy;

import javax.swing.*;

public class Exercicio04_easy {
    public static void main(String[] args) {
        int numeroDigitado = Integer.parseInt(JOptionPane.showInputDialog("Digite um inteiro"));
        int dobro = numeroDigitado * 2;
        System.out.println("O dobro do numero que você digitou é: " + dobro);
    }
}

