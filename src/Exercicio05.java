import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double lado1,lado2,lado3;

        System.out.println("Digite o lado1 ---->");
        lado1 = sc.nextDouble();

        System.out.println("Digite o lado2 ---->");
        lado2 = sc.nextDouble();

        System.out.println("Digite o lado3 ---->");
        lado3 = sc.nextDouble();

        if (lado1 < lado2 + lado3 && lado2 < lado1 + lado3 && lado3 < lado1 + lado2) {
            System.out.println("Os valores formam um triângulo");

        }
        else {
            System.out.println("Os valores não formam um triângulo");
        }
    }
}
