import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        String funnyName, verb, noun, adjective, animal, place, pastTenseVerb;

        System.out.println("Hi there,");
        System.out.println("I'm going to ask you for 7 words, then use those words to build a hilarious story. Let's go!!!");

        System.out.print("First up, give me a funny name: ");
        funnyName = sc.nextLine();
        System.out.print("Now give me a verb (action word, like run or jump): ");
        verb = sc.nextLine();
        System.out.print("Give me a noun (a person, place or thing, like ball or chair): ");
        noun = sc.nextLine();
        System.out.print("Give me an adjective (a describing word, like tiny or smelly): ");
        adjective = sc.nextLine();
        System.out.print("Name and animal: ");
        animal = sc.nextLine();
        System.out.print("Give me a place (like a city, building or country): ");
        place = sc.nextLine();
        System.out.print("Finally, give me a past tense verb (think something funny or embarrassing e.g. wet or choked): ");
        pastTenseVerb = sc.nextLine();

        //Story
        System.out.println("\n ========= Story: The Worst Superhero Ever ========== \n");
        System.out.println("My name is " + funnyName + " and I am the world's worst superhero.");
        System.out.println("My superpower is the ability to " + verb.toLowerCase() + " faster than anyone alive,");
        System.out.println("which sounds cool until you realize I can only do it when I'm holding a " + noun);
        System.out.println("My sidekick is a " + adjective.toLowerCase() + " " + animal + " who is completely useless in battle");
        System.out.println("Last Tuesday we tried to save the city but ended up accidentally destroying the entire " + place + " instead.");
        System.out.println("The villain took one look at us and started to laugh so hard he " + pastTenseVerb.toLowerCase() + " himself.");
        System.out.println("we didn't save the day, but at least we were entertaining.");
        System.out.println("\n ========= The End ========== \n");
        sc.close();
    }
}
