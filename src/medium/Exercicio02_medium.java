package medium;

import javax.swing.*;

public class Exercicio02_medium {
    public static void main(String[] args) {
        double invest = Double.parseDouble(JOptionPane.showInputDialog("Digite o quanto gostaria de investir:"));
        double juros = 0.12;
        double total = invest;


        for (int i = 0; i < 10; i++) {
            total = total + (total * juros);
            double jurosAno = total * juros;

            System.out.println("O investimento foi de: " + invest );
            System.out.println("A quantidade de juros no ano " + i + " é de: " + jurosAno);
            System.out.println("O retorno foi de: " + total);

        }
    }
}
