import java.util.Scanner;
public class Main{
    public static void main(String[] args)
    {
        // MAD LIBS GAME
        Scanner s=new Scanner(System.in);
        String adj1;
        String noun1;
        String adj2;
        String verb1;
        String adj3;
        System.out.print("Enter an adjective (description): ");
        adj1=s.nextLine();
        System.out.print("Enter a noun(animal or person): ");
        noun1=s.nextLine();
        System.out.print("Enter an adjective (description): ");
        adj2=s.nextLine();
        System.out.print("Enter a verb end with -ing(action): ");
        verb1=s.nextLine();
        System.out.print("Enter an adjective (description): ");
        adj3=s.nextLine();
        System.out.println("\n---- YOUR MAD LIB STORY----");
        System.out.println("\nToday I went to a "+adj1+ " zoo.");
        System.out.println("In an exhibit, I saw a "+noun1+ ".");
        System.out.println("The "+noun1 + " was "+adj2+" and "+verb1+"!");
        System.out.println("I was "+adj3+"!");
        System.out.println("\n------------------------------");
        s.close();
    }
}