import java.util.Random;
import java.util.Scanner;

class Guess{
    private final int Number;
    private int Guess;
    private int attempt;

    public Guess()
    {
    Random rand = new Random();
    Number = rand.nextInt(100);
    attempt = 0;
    }
    public void takeUserInput()
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Your Guess Number : ");
        Guess = sc.nextInt();
        attempt++;
    }
    public boolean isCorrectNumber(){
        if(Guess == Number){
            System.out.println("\uD83C\uDF89 Correct! You guessed the number in "+attempt+ " attempt.");
            return true;
        }
        else if(Guess > Number){
            System.out.println("Too High! Try again...");
        }
        else{
            System.out.println("Too Low! Try again...");
        }
        return false;
    }
}
public class Guessing{
    public static void main(String[] args) {
        Guess game = new Guess();
        boolean correct = false;

        System.out.println("🎯 Welcome to the Guess the Number Game!");
        System.out.println("I'm thinking of a number between 0 and 99. Can you guess it?");

        while (!correct){
            game.takeUserInput();
            correct = game.isCorrectNumber();
        }
    }
}
