package slaporrakkj;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);

        Pessoa p1 = new Pessoa();
        Calculadora calc = new Calculadora();

        System.out.println(p1.sla);

        System.out.println("Digite o valor: ");
        calc.valor = sc.nextInt();
        System.out.println(calc.calcula());

    }
}
