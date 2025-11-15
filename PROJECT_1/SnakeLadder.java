import java.util.Scanner;
import java.util.Random;

class Gamecode {
	Scanner sc = new Scanner(System.in);
	Random ran = new Random();

	public int player1Pos = 0;
	public int player2Pos = 0;
	public int winPosition = 50;

	public int[] snake = {17, 24, 34, 47, 45};
	public int[] downto = {4, 16, 12, 30, 25};

	public int[] ladder = {3, 8, 20, 28, 40};
	public int[] upto = {22, 26, 29, 48, 49};

	public void play() {
	    System.out.println(" WELCOME TO THE TWO-PLAYER SNAKE AND LADDER GAME ");
	    System.out.println("---------------------------------------------------------------");
        System.out.print("Enter player 1 name: ");
        String player1name = sc.nextLine();
        System.out.print("Enter player 2 name: ");
        String player2name = sc.nextLine();
        System.out.println("\nMATCH : "+player1name+" VS "+player2name);
        System.out.println("----------------------------------------------------------------");
        
		boolean isPlayer1Turn = true;
		while (true) {
			if (isPlayer1Turn) {
				System.out.print("\n"+player1name+", press Enter to roll the dice  ");
				sc.nextLine();
				player1Pos = movePlayer(player1Pos, player1name);
				if (player1Pos == winPosition) {
					System.out.println("\n Congratulations! "+player1name+" WINS THE GAME! ");
					break;
				}
			} else {
				System.out.print("\n"+player2name+", press Enter to roll the dice  ");
				sc.nextLine();
				player2Pos = movePlayer(player2Pos, player2name);
				if (player2Pos == winPosition) {
					System.out.println("\n Congratulations! "+player2name+" WINS THE GAME! ");
					break;
				}
			}
			System.out.println("\nCURRENT POSITIONS ");
            System.out.println(player1name + " : " + player1Pos);
            System.out.println(player2name + " : " + player2Pos);
            System.out.println("----------------------------------------------------------------");
			isPlayer1Turn = !isPlayer1Turn;
		}
	}

	public int movePlayer(int currentPos, String playername) {
		int dice = ran.nextInt(6) + 1;
		System.out.println(playername + " rolled a " + dice + "!");

		currentPos += dice;

		if (currentPos > winPosition) {
			currentPos -= dice;
			System.out.println(playername + " needs an exact number to reach 50. Stay at " + currentPos);
			return currentPos;
		}

		System.out.println(playername + " is now at position: " + currentPos);


		for (int i = 0; i < snake.length; i++) {
			if (currentPos == snake[i]) {
				System.out.println("Oops! " + playername + " got bitten by a snake! Go down to " + downto[i]);
				currentPos = downto[i];
			}
		}


		for (int i = 0; i < ladder.length; i++) {
			if (currentPos == ladder[i]) {
				System.out.println("Yay! " + playername + " climbed a ladder up to " + upto[i]);
				currentPos = upto[i];
			}
		}
		return currentPos;
	}
}

public class SnakeLadder {
	public static void main(String[] args) {
        Gamecode obj = new Gamecode();
		obj.play();
	}
}