import java.util.Scanner;
public class Questao2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] vetorA = new int[8];
        int[] vetorB = new int[8];
        for(int i = 0; i < vetorA.length; i++){
            System.out.println("Digite um numero");
            vetorA[i] = sc.nextInt();
            vetorB[i] = vetorA[i] * 3;
        }
        for(int i = 0; i < vetorB.length; i++){
            System.out.println(vetorB[i]);
        }
        sc.close();
    }
}
