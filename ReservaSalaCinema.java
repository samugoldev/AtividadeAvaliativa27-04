import java.util.Scanner;

public class ReservaSalaCinema {

    public static void main(String[] args) {
        // Criação da matriz de 6 fileiras por 8 assentos
        try (Scanner entrada = new Scanner(System.in)) {
            // Criação da matriz de 6 fileiras por 8 assentos
            int[][] sala = new int[6][8];
            int opcao = 0;
            
            // Estrutura de repetição para manter o menu ativo
            while (opcao != 5) {
                System.out.println("\n1. Reservar\n2. Cancelar\n3. Mapa\n4. Estatisticas\n5. Sair");
                System.out.print("Escolha: ");
                opcao = entrada.nextInt();
                
                // Bloco para realizar a reserva do assento (mudar de 0 para 1)
                switch (opcao) {
                    case 1:
                    {
                        System.out.print("Fileira (1-6): ");
                        int f = entrada.nextInt();
                        System.out.print("Assento (1-8): ");
                        int a = entrada.nextInt();
                        // Verificação se a posição existe e se está livre
                        if (f >= 1 && f <= 6 && a >= 1 && a <= 8) {
                            if (sala[f - 1][a - 1] == 0) {
                                sala[f - 1][a - 1] = 1;
                                System.out.println("Sucesso.");
                            } else {
                                System.out.println("Ocupado.");
                            }
                        } else {
                            System.out.println("Invalido.");
                        }       break;
                    }
                    case 2:
                    {
                        System.out.print("Fileira (1-6): ");
                        int f = entrada.nextInt();
                        System.out.print("Assento (1-8): ");
                        int a = entrada.nextInt();
                        // Verificação se a posição existe e se está ocupada
                        if (f >= 1 && f <= 6 && a >= 1 && a <= 8) {
                            if (sala[f - 1][a - 1] == 1) {
                                sala[f - 1][a - 1] = 0;
                                System.out.println("Cancelado.");
                            } else {
                                System.out.println("Livre.");
                            }
                        } else {
                            System.out.println("Invalido.");
                        }       break;
                    }
                    case 3:
                        for (int i = 0; i < 6; i++) {
                            System.out.print("Fileira " + (i + 1) + ": ");
                            for (int j = 0; j < 8; j++) {
                                System.out.print(sala[i][j] + " ");
                            }
                            System.out.println();
                        }   break;
                    case 4:
                        int ocupados = 0;
                        for (int i = 0; i < 6; i++) {
                            for (int j = 0; j < 8; j++) {
                                if (sala[i][j] == 1) {
                                    ocupados++;
                                }
                            }
                        }   int livres = 48 - ocupados;
                        double perc = (ocupados * 100.0) / 48;
                        System.out.println("Livres: " + livres);
                        System.out.println("Ocupados: " + ocupados);
                        System.out.printf("Ocupacao: %.2f%%\n", perc);
                        break;
                    case 5:
                        System.out.println("Saindo...");
                        break;
                    default:
                        break;
                }
            }
        }
    }
}