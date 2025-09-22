package easy;

import javax.swing.*;

public class Exercicio07_easy {
    public static void main(String[] args) {
        double salario = Double.parseDouble(JOptionPane.showInputDialog("Quanto você ganha, conta pro pai:"));
        double inss;

        if (salario <= 1320.00) {
            inss = salario * 0.075;
            System.out.println("O valor a ser pago pelo inss é:" + inss);
        }
        if (salario >= 1320.01 && salario <= 2571.29) {
            inss = salario * 0.09;
            System.out.println("O valor a ser pago pelo inss é:" + inss);
        }
        if (salario >= 2571.30 && salario <= 3856.94) {
            inss = salario * 0.12;
            System.out.println("O valor a ser pago pelo inss é:" + inss);
        }
        if (salario >= 3856.95 && salario <= 7507.49) {
            inss = salario * 0.14;
            System.out.println("O valor a ser pago pelo inss é:" + inss);
        }
        if (salario > 7507.49) {
            inss = 1051.0486;
            System.out.println("O valor a ser pago pelo inss é:" + inss);
        }
    }
}
