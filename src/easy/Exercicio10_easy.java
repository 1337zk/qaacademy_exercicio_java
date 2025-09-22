package easy;

import javax.swing.*;

public class Exercicio10_easy {
    public static void main(String[] args) {
        double invest = Double.parseDouble(JOptionPane.showInputDialog("Quanto gostaria de investir?"));
        double taxa = 0.12;
        int tempoinvest = 10;

        taxa = (taxa * tempoinvest);
        double valortotal = (invest * taxa + invest);

        System.out.println("O valor investido é: " + invest);
        System.out.println("O valor do juros é: " + taxa * 100 + "%");
        System.out.println("O valor total depois do investimento é: " + valortotal);
    }
}
