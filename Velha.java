import java.util.Scanner;

public class Velha {

    public static int checkVictory(String[] vitoria) {

        if (
            (vitoria[0].contains("X") && vitoria[1].contains("X") && vitoria[2].contains("X")) ||
            (vitoria[3].contains("X") && vitoria[4].contains("X") && vitoria[5].contains("X")) ||
            (vitoria[6].contains("X") && vitoria[7].contains("X") && vitoria[8].contains("X")) ||
            (vitoria[0].contains("X") && vitoria[3].contains("X") && vitoria[6].contains("X")) ||
            (vitoria[1].contains("X") && vitoria[4].contains("X") && vitoria[7].contains("X")) ||
            (vitoria[2].contains("X") && vitoria[5].contains("X") && vitoria[8].contains("X")) ||
            (vitoria[0].contains("X") && vitoria[4].contains("X") && vitoria[8].contains("X")) ||
            (vitoria[2].contains("X") && vitoria[4].contains("X") && vitoria[6].contains("X")) 
        ) {
            return  1;
        } else if (
            (vitoria[0].contains("O") && vitoria[1].contains("O") && vitoria[2].contains("O")) ||
            (vitoria[3].contains("O") && vitoria[4].contains("O") && vitoria[5].contains("O")) ||
            (vitoria[6].contains("O") && vitoria[7].contains("O") && vitoria[8].contains("O")) ||
            (vitoria[0].contains("O") && vitoria[3].contains("O") && vitoria[6].contains("O")) ||
            (vitoria[1].contains("O") && vitoria[4].contains("O") && vitoria[7].contains("O")) ||
            (vitoria[2].contains("O") && vitoria[5].contains("O") && vitoria[8].contains("O")) ||
            (vitoria[0].contains("O") && vitoria[4].contains("O") && vitoria[8].contains("O")) ||
            (vitoria[2].contains("O") && vitoria[4].contains("O") && vitoria[6].contains("O")) 
        ) {
           return 2;
        } else {
            return 0;
        }

    }
    public static void main(String[] args) {
        Scanner digitar = new Scanner(System.in);

        String[] layoutGame = {
            "---|", "---", "|---",
            "---+", "---", "+---",
            "---|", "---", "|---"
        };

        Boolean[] PrenchBy  = {
            false, false, false,
            false, false, false,
            false, false, false
        };
        Boolean veriErr = false;

        int i, turn = 1;
        int verificar = 0;

        

        while (true) {
            System.out.println("\n");
            for (i = 0; i < layoutGame.length;i++) {
                if (i == 2 || i == 5 || i == 8) {
                    System.out.printf("%s\n", layoutGame[i]);
                } else {
                    System.out.printf("%s", layoutGame[i]);
                }
            }
            System.out.printf("\nDigite a posição X (linha) a ser jogda: ");
            int positionX = digitar.nextInt();

            System.out.printf("Digite a posição Y (coluna) a ser jogda: ");
            int positionY = digitar.nextInt();

            if (positionX == 1 && positionY == 1 && turn % 2 != 0 && PrenchBy[0] == false) {
                layoutGame[0] = "-X-|";
                PrenchBy[0] = true;
                turn += 1;
                verificar = checkVictory(layoutGame);
            } else if (positionX == 1 && positionY == 1 && turn % 2 == 0 && PrenchBy[0] == false) {
                layoutGame[0] = "-O-|";
                PrenchBy[0] = true;
                turn += 1;
                verificar = checkVictory(layoutGame);
            } else if (positionX == 1 && positionY == 2 && turn % 2 != 0 && PrenchBy[1] == false) {
                layoutGame[1] = "-X-";
                PrenchBy[1] = true;
                turn += 1;
                verificar = checkVictory(layoutGame);
            } else if (positionX == 1 && positionY == 2 && turn % 2 == 0 && PrenchBy[1] == false) {
                layoutGame[1] = "-O-";
                PrenchBy[1] = true;
                turn += 1;
                verificar = checkVictory(layoutGame);
            } else if (positionX == 1 && positionY == 3 && turn % 2 != 0 && PrenchBy[2] == false) {
                layoutGame[2] = "|-X-";
                PrenchBy[2] = true;
                turn += 1;
                verificar = checkVictory(layoutGame);
            } else if (positionX == 1 && positionY == 3 && turn % 2 == 0 && PrenchBy[2] == false) {
                layoutGame[2] = "|-O-";
                PrenchBy[2] = true;
                turn += 1;
                verificar = checkVictory(layoutGame);
            } else if (positionX == 2 && positionY == 1 && turn % 2 != 0 && PrenchBy[3] == false) {
                layoutGame[3] = "-X-+";
                PrenchBy[3] = true;
                turn += 1;
                verificar = checkVictory(layoutGame);
            } else if (positionX == 2 && positionY == 1 && turn % 2 == 0 && PrenchBy[3] == false) {
                layoutGame[3] = "-O-+";
                PrenchBy[3] = true;
                turn += 1;
                verificar = checkVictory(layoutGame);
            } else if (positionX == 2 && positionY == 2 && turn % 2 != 0 && PrenchBy[4] == false) {
                layoutGame[4] = "-X-";
                PrenchBy[4] = true;
                turn += 1;
            } else if (positionX == 2 && positionY == 2 && turn % 2 == 0 && PrenchBy[4] == false) {
                layoutGame[4] = "-O-";
                PrenchBy[4] = true;
                turn += 1;
                verificar = checkVictory(layoutGame);
            } else if (positionX == 2 && positionY == 3 && turn % 2 != 0 && PrenchBy[5] == false) {
                layoutGame[5] = "+-X-";
                PrenchBy[5] = true;
                turn += 1;
                verificar = checkVictory(layoutGame);
            } else if (positionX == 2 && positionY == 3 && turn % 2 == 0 && PrenchBy[5] == false) {
                layoutGame[5] = "+-O-";
                PrenchBy[5] = true;
                turn += 1;
                verificar = checkVictory(layoutGame);
            } else if (positionX == 3 && positionY == 1 && turn % 2 != 0 && PrenchBy[6] == false) {
                layoutGame[6] = "-X-|";
                PrenchBy[6] = true;
                turn += 1;
                verificar = checkVictory(layoutGame);
            } else if (positionX == 3 && positionY == 1 && turn % 2 == 0 && PrenchBy[6] == false) {
                layoutGame[6] = "-O-|";
                PrenchBy[6] = true;
                turn += 1;
                verificar = checkVictory(layoutGame);
            } else if (positionX == 3 && positionY == 2 && turn % 2 != 0 && PrenchBy[7] == false) {
                layoutGame[7] = "-X-";
                PrenchBy[7] = true;
                turn += 1;
                verificar = checkVictory(layoutGame);
            } else if (positionX == 3 && positionY == 2 && turn % 2 == 0 && PrenchBy[7] == false) {
                layoutGame[7] = "-O-";
                PrenchBy[7] = true;
                turn += 1;
                verificar = checkVictory(layoutGame);
            } else if (positionX == 3 && positionY == 3 && turn % 2 != 0 && PrenchBy[8] == false) {
                layoutGame[8] = "|-X-";
                PrenchBy[8] = true;
                turn += 1;
                verificar = checkVictory(layoutGame);
            } else if (positionX == 3 && positionY == 3 && turn % 2 == 0 && PrenchBy[8] == false) {
                layoutGame[8] = "|-O-";
                PrenchBy[8] = true;
                turn += 1;
                verificar = checkVictory(layoutGame);
            } else {
                System.out.println("\nLugar oculpado ou jogada errada!\n");
                continue;
            }

            // for (i = 0; i < PrenchBy.length;i++) {
            //     if (PrenchBy[i].equals(true)) {
            //         veriErr = true;
            //         break;
            //     }
            // }

            // if (veriErr) {
            //     System.out.println("\nVELHA!");
            //     break;
            // } 

            if (verificar == 1) {
                System.out.println("\nO jogador X venceu");
                break;
            } else if (verificar == 2) {
                System.out.println("\nO jogador O venceu");
                break;
            } else {
                continue;
            }
        }

        System.out.println("\nEncerrado!");
    }
}