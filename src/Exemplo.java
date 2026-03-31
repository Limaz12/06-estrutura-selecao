import java.util.Scanner;

public class Exemplo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double nota1, nota2, media;

        System.out.println("Digite sua Primeira Nota ");
        nota1 = sc.nextDouble();

        System.out.println("Digite sua Segunda Nota ");
        nota2 = sc.nextDouble();

        media = (nota1 + nota2) / 2;
        System.out.println("Média - " + media);

        if (media >= 6) {
            System.out.println("Você Passou");

        }
        else {
            System.out.println("Você Não Passou");
        }
     }
   }
