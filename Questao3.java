import java.util.Scanner;
public class Questao3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] poltrona = new int[20][10];
        int escolha = 0;
        int choice = 0;
        int contador = 0;
        //-1 = vazio
        //1 = ocupado
        for(int i = 0; i < poltrona.length; i++){
            for(int j = 0; j < poltrona[i].length; j++){
                poltrona[i][j] = -1;
            }
        }
        do{
            System.out.println("1 - Vender Ingresso");
            System.out.println("2 - Exibir total de ingressos vendidos");
            System.out.println("3 - Exibir mapa");
            System.out.println("4 - Sair");
            escolha = sc.nextInt();
                switch(escolha){
                case 1:
                    do{
                       System.out.println("Digite 0 para sair e qualquer outro número para continuar");
                        choice = sc.nextInt();
                        if(choice == 0){
                            break;
                        }else{
                            System.out.println("Digite a poltrona que você deseja: ");
                            int i = 0;
                            int j = 0;

                            System.out.print("Linha (0-19): ");
                            i = sc.nextInt();
                            System.out.print("Fileira (0-9): ");
                            j = sc.nextInt();

                            if(i < 0 || i > 19 || j < 0 || j > 9){
                                System.out.println("Opção inválida!");
                                continue;
                            }

                            System.out.println();
                            if(poltrona[i][j] == -1){
                                System.out.println("Obrigada por comprar! O ingresso na posição (" + i + ", " + j + ") é seu.");
                                poltrona[i][j] = 1;
                                contador++;
                            } else {
                                System.out.println("Ingresso já vendido.");
                            }
                        } 
                    }while(true);
                    
                    break;

                case 2:
                    System.out.println("Total de ingressos vendidos: " + contador);
                    break;

                case 3:
                    for(int k = 0; k < poltrona.length; k++){
                        for(int l = 0; l < poltrona[k].length; l++){
                            System.out.print(poltrona[k][l] + " ");
                        }
                    }
                    break;

                default:
                    System.out.println("Opção inválida! ");
            }
        }while(escolha != 4);
        
        sc.close();
    }
}
