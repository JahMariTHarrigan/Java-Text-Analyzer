import java.util.Scanner;

public class PortFive {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Please enter a String:");
        String input = scan.nextLine();
        
        // 3 Lines to count the 3 variables used
        int vowels = 0;
        int consonants = 0;
        int special = 0;

        // (Converts to lowercase) (Ask later in study table why I can't do only upper or both)
        input = input.toLowerCase();

        // Loop that reads through the words 1 character a time
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            // Line checks character to see if it's a letter from a to z (capitals aren't turn to lowercase)
            if (ch >= 'a' && ch <= 'z') {
            

                // This line checks if it is a vowel and if not (else) its a consonant and if it's not that (else) its "special" (ask about adding y at study table)
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
                    vowels++;
                else
                    consonants++;
            }
            else {
                // (Anything that is isn't a letter is considered "special")              
                special++;
            }
        }

        System.out.println("\nYour String Was: " + input);
        System.out.println("\nYour String Contains " + vowels + " Vowels");
        System.out.println("Your String Contains " + consonants + " Consonants");
        System.out.println("Your String Contains " + special + " Special Characters");
    }
}