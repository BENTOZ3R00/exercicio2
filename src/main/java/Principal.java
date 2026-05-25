import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
       
        System.out.println("digite sua idade!");
        int idade = scanner .nextInt();
        
        if (idade >= 18){   
            System.out.println("Você PODE VOTAR");
        }else{ 
            System.out.println("Você Não pode VOTAR");
    
    }
        scanner .close();
}
}