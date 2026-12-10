import java.util.Scanner;

public class CharacterQuiz {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String again = "YES";

        while (again.equals("YES")) {

        int altruism = 0;
        int creativity = 0;
        int logic = 0;

        System.out.println("Hi! Make sure to answer using uppercase letters :) Have fun!");
        System.out.println();
        System.out.println();
        System.out.println("Lying in bed, you feel serene, about to fall asleep. Your thoughts begin to slow, and you sense your eyes growing heavy as sleep takes hold. A deep peace settles over you, except for a strange feeling you can't quite decipher");
        System.out.println();
        System.out.println("The world settles into something unfamiliar. It takes you a moment to understand: this is a dream. Nearby, a shadow trembles and stretches, folding itself into a human shape. You notice someone is struggling, though you can't yet tell against what.");
        System.out.println("A) Step in and help     B) Reshape the dream to change the scene");
        String D1 = input.nextLine();

        if (D1.equals("A")) {
            altruism++;
        } else if (D1.equals("B")) {
            creativity++;
        }

        System.out.println("The moment passes, and the figure fades with it, pulled away by something you can't control. Moments of your life flicker past like screens of memory. As you reach for them, they begin to form a bridge that is fragile and constantly shifting, held together only by the connections you make. How do you arrange these moments of your life?");
        System.out.println("A) Sort by time     B) Sort by feeling");
        String D2 = input.nextLine();
        if (D2.equals("A")) {
            logic++;
        } else if (D2.equals("B")) {
            creativity++;
        }

        System.out.println("The bridge leads into a crowd, faces drifting past like smoke. Someone cries out. It sounds familiar, insistent. Everything in you wants to stop, but a colder thought creeps in: dreams don't always show the truth. What if chasing it only pulls you further from waking up?");
        System.out.println("A) Pretend and keep walking    B) Help ");
        String D3 = input.nextLine();
        if (D3.equals("A")) {
            logic++;
         } else if (D3.equals("B")){
            altruism++;
         }


        System.out.println("No matter what you decided, the crowd dissolves into mist, and a map appears in your hand. Its paths don't match anything around you. Somewhere between the paper and the world in front of you, one of them is wrong.");
        System.out.println("A)Trust the map     B) Trust your gut");
        String D4 = input.nextLine();
        if (D4.equals("A")) {
            logic++;
        } else if (D4.equals("B")) {
            creativity++;
        }

        System.out.println("The path bends one last time, and somehow, impossibly, it leads back to where you started, next to the figure that first needed help. The map in your hand has gone blank.");
        System.out.println("A) Step forward     B) Turn back");
        String D5 = input.nextLine();
        if (D5.equals("A")) {
            creativity++;
        } else if (D5.equals("B")) {
            altruism++;
        }

        if (altruism > creativity && altruism > logic) {
            System.out.println("Root Firm: You measure your strength not by what you can carry alone, but by who you refuse to let fall. ");
        } else if (creativity > altruism && creativity > logic) {
            System.out.println("Loose Wings: Freedom isn't the absence of a path - it's knowing you can make a new one.");
        } else if (logic > altruism && logic > creativity ) {
            System.out.println("Clear North: You know the right path isn't always the easiest to see but you find it");
        } else {
            System.out.println("Joker: No single part of you rules the others. You move through the world carrying all of it. Your heart, mind, and instinct are balanced.");
        }

        System.out.println("You wake up. The map is gone. But you understand now. Every path it drew, every wrong turn, was leading you in a circle back to yourself.");
        System.out.println();

        System.out.println("Do you want to dream again? (YES/NO)");
        again = input.nextLine();

        }

        input.close();



    }

}
