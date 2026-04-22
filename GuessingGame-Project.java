import java.util.Scanner;
class GuessingGame {
    int random;
    GuessingGame(){
        random = (int) Math.ceil(Math.random() * 100);
    }

    int GuessingGame(int guessNumber){
        return guessNumber-random;
    }

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        GuessingGame game = new GuessingGame();
        System.out.println("Welcome to guesing game! Guess the number between 1 to 100:");

        int guess;
        int result;
        do{
            System.out.print("Please Guess the number:");
            guess = input.nextInt();
            result = game.GuessingGame(guess);

            if(result == 0){
                System.out.println("Congratulation bro, You are guess Correct");
            }
            else if(result < 0){
                System.out.println("Please Guess a Higher Number:");
            }
            else{
                System.out.println("Please Guess a Lower Number:");
            }
        }while(result!=0);
    }

}






