import java.util.Scanner;

public class Questao1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nomes = new String[15];
        int controle = nomes.length - 1;
        for(int i = 0; i < nomes.length; i++){
            System.out.println("Digite um nome:");
            nomes[i] = sc.nextLine();
        }
        for(int i = 0; i < nomes.length; i++){
            System.out.println(nomes[controle - i]);
        }
        sc.close();
    }
}
