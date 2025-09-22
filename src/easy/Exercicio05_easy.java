package easy;

import javax.swing.*;

public class Exercicio05_easy {

    public static void main(String[] args) {
        int primeiroValor = Integer.parseInt(JOptionPane.showInputDialog("Digite o primeiro número inteiro:"));
        int segundoValor = Integer.parseInt(JOptionPane.showInputDialog("Digite o segundo número inteiro:"));
        int terceiroValor = Integer.parseInt(JOptionPane.showInputDialog("Digite o terceiro número inteiro:"));

        System.out.println("O primeiro valor é:" + primeiroValor);
        System.out.println("O segundo valor é:" + segundoValor);
        System.out.println("O terceiro valor é:" + terceiroValor);

        int soma = primeiroValor + segundoValor + terceiroValor;

        System.out.println("A soma dos três valores é:" + soma);

        int sub = segundoValor - primeiroValor;
        System.out.println("A subtração dos três valores é" + sub);

        int mult = primeiroValor * segundoValor * terceiroValor;
        System.out.println("A multiplicação dos três valores é:" + mult);

        double media = mult / 3.0;
        System.out.println("A média é:" + media);


    }
}
