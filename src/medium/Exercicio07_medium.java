package medium;

import javax.swing.*;

public class Exercicio07_medium {
    public static void main(String[] args) {
        String[] mes = new String[12];

        mes[0] = "Janeiro";
        mes[1] = "Fevereiro";
        mes[2] = "Março";
        mes[3] = "Abril";
        mes[4] = "Maio";
        mes[5] = "Junho";
        mes[6] = "Julho";
        mes[7] = "Agosto";
        mes[8] = "Setembro";
        mes[9] = "Outubro";
        mes[10] = "Novembro";
        mes[11] = "Dezembro";
        //Exercicio 07

        //Exercicio 08

        for (int i = 0; i < mes.length; i++) {
            System.out.println("O mês " + (i + 1) + " é " + mes[i]);
        }
    }
}
