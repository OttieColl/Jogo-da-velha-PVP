import java.util.Scanner;
import java.lang.String;

public class JdV {
    static void main(String[] args) {
//inicializando variáveis
        char[][] board = {
                {' ', ' ', ' '},
                {' ', ' ', ' '},
                {' ', ' ', ' '}};
        String play;
        int cont = 0, x, y;
        boolean loop = true;
        Scanner input = new Scanner(System.in);
//Início do programa
        IO.println("""
                Vamos jogar o Jogo da Velha! Para jogar digite o valor da linha juntamente com o da coluna:
                (ex: linha '2' coluna '1' seria '2-1')
                'X' começa:""");
        showMatrix(board);

        while (loop) {
//Reseta o tabuleiro se der velha
            if (cont == 9) {
                IO.println("Deu velha!!\n'X' começa:");
                board = new char[][]{
                        {' ', ' ', ' '},
                        {' ', ' ', ' '},
                        {' ', ' ', ' '}};
                showMatrix(board);
                cont = 0;
            }
//Verifica se há açguma linha ou coluna completa e quem ganhou
            for (int i = 0; i < 3; i++) {
                if (((board[i][0] == 'X') & (board[i][1] == 'X') & (board[i][2] == 'X')) ||
                        ((board[0][i] == 'X') & (board[1][i] == 'X') & (board[2][i] == 'X'))) {
                    IO.print("'X' ganhou!!");
                    loop = !loop;
                } else if (((board[i][0] == 'O') & (board[i][1] == 'O') & (board[i][2] == 'O')) ||
                        ((board[0][i] == 'O') & (board[1][i] == 'O') & (board[2][i] == 'O'))) {
                    IO.print("'O' ganhou!!");
                    loop = !loop;
                }
            }
//Verifica se há alguma diagonal completa e quem ganhou
            if (((board[0][0] == 'X') & (board[1][1] == 'X') & (board[2][2] == 'X')) ||
                    ((board[0][2] == 'X') & (board[1][1] == 'X') & (board[2][0] == 'X'))) {
                IO.print("'X' ganhou!!");
                loop = !loop;
            } else if (((board[0][0] == 'O') & (board[1][1] == 'O') & (board[2][2] == 'O')) ||
                    ((board[0][2] == 'O') & (board[1][1] == 'O') & (board[2][2] == 'O'))) {
                IO.print("'O' ganhou!!");
                loop = !loop;
            }
//Lê e decodifica a jogada
            play = input.nextLine();
            x = Integer.parseInt(play.substring(0, 1)) - 1;
            y = Integer.parseInt(play.substring(2)) - 1;
//Dita de quem é a vez e se a jogada é válida
            if ((cont % 2 == 0) & (board[x][y] == ' ')) {
                board[x][y] = 'X';
                IO.println("É a vez de 'O'");
                cont = cont + 1;
            } else if (board[x][y] == ' ') {
                board[x][y] = 'O';
                IO.println("É a vez de 'X'");
                cont = cont + 1;
            } else {
                IO.println(String.format("A posição %d-%d já está preenchida.", x + 1, y + 1));
            }
            showMatrix(board);
//Condição de parada
            if (!loop) break;
        }
    }
    //Função que mostra o tabuleiro
    public static void showMatrix(char[][] matrix) {
        IO.println("   1  2  3");
        for (int i = 0; i < 3; i++) {
            IO.print((i + 1 + " "));
            for (int j = 0; j < 3; j++) {
                IO.print("[" + matrix[i][j] + "]");
            }
            IO.println();
        }
    }
}