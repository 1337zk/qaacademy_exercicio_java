package easy;

import javax.swing.*;

public class Exercicio06_easy {
    public static void main(String[] args) {

        double prova = Double.parseDouble(JOptionPane.showInputDialog("Digite a nota da primeira prova:"));
        double prova1 = Double.parseDouble(JOptionPane.showInputDialog("Digite a nota da segunda prova:"));
        double media = (prova + prova1) / 2;

        System.out.println("A média é: " + media);

        if (media > 5) {
            System.out.println("Aprovado");
        } else if (media == 5) {
            System.out.println("Exame");
        } else {
            System.out.println("Reprovado");
        }


    }
}
