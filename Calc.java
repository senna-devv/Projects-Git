import java.util.Scanner;
public class Calc {
    public static void main(String[] args) {
        
        int num1, num2;
        int op;

        System.out.println("Digite o primeiro numero:");
        try (Scanner sc = new Scanner (System.in)) {
            num1 = sc.nextInt();
            System.out.println("Digite o segundo numero:");
            num2 = sc.nextInt();
            System.out.println("Digite o valor da Operação:");
            System.out.println("1-Soma");
            System.out.println("2-Subtracao");
            System.out.println("3-Multiplicacao");
            System.out.println("4-Divisao");
            System.out.println("----------------------------------------------------------------------------------");
            op = sc.nextInt();
        }
        if (op > 4 || op < 1) {
                System.out.println("Operacao invalida");
            }
            if (op == 1) {
                System.out.println("A soma é: " + (num1 + num2));
            }
            if (op == 2) {
                System.out.println("A subtracao é: " + (num1 - num2));
            }
            if (op == 3) {
                System.out.println("A multiplicacao é: " + (num1 * num2));
            }
            if (op == 4) {
                System.out.println("A divisao é: " + (num1/num2));
            }
                }
            }