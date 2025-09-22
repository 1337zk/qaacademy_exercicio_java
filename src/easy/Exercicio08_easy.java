package easy;

import javax.swing.*;

public class Exercicio08_easy {
    public static void main(String[] args) {
        double salario = Double.parseDouble(JOptionPane.showInputDialog("Quanto você ganha, conta pro pai:"));
        System.out.println("O valor do seu salário bruto é: " + salario);
        double ir = 0.0;
        double liq = 0.0;


        if (salario <= 2112.00) {
            System.out.println("O valor do salário líquido é:" +salario);
            System.out.println("Isento do imposto de renda.");

        } else if (salario >= 2112.01 && salario <= 2826.65) {

            ir = (salario * 0.075) - 158.4;
            liq = (salario - ir);
            System.out.println("O valor do salário líquido é:" + liq);
            System.out.println("O valor do imposto de renda é:" + ir);

        } else if (salario >= 2826.66 && salario <= 3751.05) {

            ir = (salario * 0.15) - 370.40;
            liq = (salario - ir);
            System.out.println("O valor do salário líquido é:" + liq);
            System.out.println("O valor do imposto de renda é:" + ir);

        } else if (salario >= 3751.06 && salario <= 4664.68) {

            ir = (salario * 0.225) - 651.73;
            liq = (salario - ir);
            System.out.println("O valor do salário líquido é:" + liq);
            System.out.println("O valor do imposto de renda é:" + ir);

        } else if (salario > 4664.68) {

            ir = (salario * 0.275) - 884.96;
            liq = (salario - ir);
            System.out.println("O valor do salário líquido é:" + liq);
            System.out.println("O valor do imposto de renda é:" + ir);
        }
    }
}