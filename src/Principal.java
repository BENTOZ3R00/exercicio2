
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("escreva sua idade");
        int idade = sc.nextInt();

        if (idade <= 18) {
            System.out.println("Voce NAO pode VOTAR");
        } else {
            System.out.println("Voce PODE votar");
        }

    }

}
