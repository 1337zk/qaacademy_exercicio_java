package medium;

import javax.swing.*;

public class Exercicio05_medium {
    public static void main(String[] args) {
        int menor;
        int[] numero;
        numero = new int[5];
        numero[0] = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro:"));
        numero[1] = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro:"));
        numero[2] = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro:"));
        numero[3] = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro:"));
        numero[4] = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro:"));

        menor = numero[0];
        for (int i = 1; i < numero.length; i++) {
            if (numero[i] < menor)
                menor = numero[i];
        }
        System.out.println("O menor número é: " + menor);
    }
}


