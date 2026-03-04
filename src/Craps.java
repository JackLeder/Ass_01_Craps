
import java.util.Random;
import java.util.Scanner;

public class Craps {
    public static void main(String[] args) {
        Random generator = new Random();
        Scanner input = new Scanner(System.in);
        int die1;
        int die2;
        int sum;
        int rollCount = 0;
        int point = 0;
        boolean pointfinish = false;
        boolean done = false;


        do{
            die1 = generator.nextInt(6) + 1;
            die2 = generator.nextInt(6) + 1;
            sum = die1 + die2;
            System.out.printf("%-10s%-10s%-10s%-10s%n", "Roll", "Die1", "Die2", "Sum");
            System.out.println("----------------------------------------------------------");
            rollCount++;
            System.out.printf("%-10s%-10s%-10s%-10s%n", rollCount, die1, die2, sum);

            try{
                Thread.sleep(1000);
            }
            catch (InterruptedException e) {
                e.printStackTrace();
            }

            if (sum == 2 || sum == 3 || sum == 12){
                System.out.println("you crapped out! play again? (yes/no)");
                if (input.nextLine().equalsIgnoreCase("yes")) {
                    done = false;
                } else {
                    done = true;
                }
            }else if (sum == 7 || sum == 11) {
                System.out.println("you natural you win! play again? (yes/no)");
                if (input.nextLine().equalsIgnoreCase("yes")) {
                    done = false;
                } else {
                    done = true;
                }
            } else{
                System.out.println("point is " + sum + " keep rolling until you get a 7 or the point!");
                point = sum;

                try{
                    Thread.sleep(1000);
                }
                catch (InterruptedException e) {
                    e.printStackTrace();
                }

                do{
                    die1  = generator.nextInt(6) + 1;
                    die2 = generator.nextInt(6) + 1;
                    sum = die1 + die2;
                    rollCount++;
                    System.out.printf("%-10s%-10s%-10s%-10s%n", rollCount, die1, die2, sum);
                    if (sum == 7) {
                        System.out.println("you crapped out! play again? (yes/no)");
                        if (input.nextLine().equalsIgnoreCase("yes")) {
                            done = false;
                        } else {
                            done = true;
                        }
                        pointfinish = true;

                    } else if (sum == point) {
                        System.out.println("you win! play again? (yes/no)");
                        if (input.nextLine().equalsIgnoreCase("yes")) {
                            done = false;
                        } else {
                            done = true;
                        }
                        pointfinish = true;
                    }
                }while(!pointfinish);

            }



        }while(!done);

    }
}
