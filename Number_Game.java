import java.util.Scanner;

public class Number_Game {
    public static void main(String[] args) {

        Scanner scn = new Scanner(System.in);                

        int chances = 8;
        int finals = 0;
        boolean PlayAgain = true;

        System.out.println("Welcome Buddy!");
        System.out.println("Hey Buddy you have about" + chances + "to win the game");
      
        while(PlayAgain){
            int rand = getrandN(1,100);
            boolean guess = false;

            for(int i=0; i<chances; i++) {
                System.out.println("Chance" + (i+1)+" Enter your guess:");
                int user = scn.nextInt();
                if(user==rand){
                    guess = true;
                    finals+=1;
                    System.out.println("You Won it!");
                    break;
                }
                else if(user>rand){
                    System.out.println("Too High");
                }
                else{
                    System.out.println("Too Low");
                }
            }
            if(guess==false) {
                System.out.println("Sorry buddy you lost the Chances"+rand);
            }
            System.out.println("Do you want to play Again(y/n)");
            String PA = scn.next();
            PlayAgain = PA.equalsIgnoreCase("y");
        }
        System.out.println("That is it Buddy, Hope you enjoyed it");
        System.out.println("Here is your score"+finals);
        scn.close();
        
    }
        public static int getrandN(int min, int max) {
            return(int)(Math.random()*(max-min+1)+min);
        }

    }