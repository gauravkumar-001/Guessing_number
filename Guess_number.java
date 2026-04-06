import java.util.*;
public class Guess_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        System.out.println("🙏 WELCOME TO GUESSING NUMBER GAME 🙏");
        System.out.println("pls select difficulty");
        System.out.println("1: easy (1-50)");
        System.out.println("2: medium (1-100)");
        System.out.println("3: hard (1-200)");
        int choice = sc.nextInt();
        int max = 100;
        if (choice == 1)
            max = 50;
        if (choice == 2)
            max = 100;
        if (choice == 3)
            max = 200;
        int no = rand.nextInt(max);
        int guess = 0;
        int attempt = 0;
        int hint;
        boolean found = false;
        System.out.println("------INFORMATION ABOUT THIS GAME------");
        System.out.println("You have only 5 attempts.\nYou can use a hint if needed (available for the last chance).");
        System.out.println();
        System.out.println("--------LETS START BRO🫡--------");
        System.out.println("guessing the no: between 1 and " + max);

        while (attempt != 6) {
            System.out.println("enter your guess number :");
            guess = sc.nextInt();
            attempt = attempt + 1;
            if (guess == no) {
                System.out.println("congratulation🥳 bro u  guess in " + attempt + " attempt");
                found = true;
            } else if (guess < no) {
                System.out.println("Too low !");
            } else {
                System.out.println("Too high");
            }

            if (attempt == 5) {
                System.out.println("Do u want hint (only for one chance)\nGive answer as 1-Yes/2-No");
                hint = sc.nextInt();
                if (hint == 1) {
                    System.out.println("So ok we are giving a hint and remember this is your last chance!!🤞");
                    if (no % 2 == 0) {
                        System.out.println("your guessing no: is even 😁");
                    } else {
                        System.out.println("your guessing no: is odd 😁");
                    }
                } else {
                    break;
                }
            }
        }
        if (found == false) {
            System.out.println("sorry bro 🫣! pls try next time 🤞");
            System.out.println("your guessing number was " + no);
        }
        
    }
}
