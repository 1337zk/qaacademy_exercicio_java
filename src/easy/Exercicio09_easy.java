package easy;

import javax.swing.*;

public class Exercicio09_easy {
    public static void main(String[] args) {
        int numerotab = Integer.parseInt(JOptionPane.showInputDialog("Digite um número de 1 a 10 á ser tabulado:"));

        if (numerotab <= 1 || numerotab >= 10) {

            System.out.println("Voce digitou um número inválido, tente novamente!");
            return;
        }
        for (int i = 1; i <=10 ; i++) {
            System.out.println(numerotab + " + " + i + " = " + (numerotab * i));
        }
        }
    }