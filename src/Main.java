import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Informe seu primeiro nome: ");
        String nome = sc.next();

        System.out.println("Qual o seu sobrenome?");
        String sobrenome = sc.next();

        String nometudo = nome + " " + sobrenome;
        System.out.println("Seu nome completo é " + nometudo);

        System.out.println(nometudo + ", agora me diga sua idade.");
        int idade = sc.nextInt();

        System.out.println("Qual a sua altura em metros? ");
        double altura = sc.nextDouble();
        System.out.println("Sua altura é " + altura);

        sc.close();
    }
}