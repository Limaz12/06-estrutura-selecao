import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int Ano;

        System.out.println("Informe o Ano");
        Ano = sc.nextInt();

        if((Ano % 4 == 0 && Ano % 100 != 0) || Ano % 400 == 0) {
            System.out.println(Ano + " É bissexto");
        }
        else {
            System.out.println(Ano + " Não é bissexto");
        }
    }
}
