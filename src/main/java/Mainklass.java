import java.util.Scanner;//För att läsa text från användaren


public class Mainklass {//Huvudklassen som innehåller mainmetod
    public static void main(String[] args) { //Standard Java entrypoint
        Scanner scanner = new Scanner(System.in);//Läser användarens inmatning från konsolen
        Logikklass converter = new Logikklass();// Logikklass som gör konverteringarna (text ↔ morse).

        while (true) {//Startar en loop med menyalternativ som körs tills användaren avslutar.
            System.out.println("\n--- Morse Converter ---");
            System.out.println("1. Text till morsekod");
            System.out.println("2. Morse till text");
            System.out.println("3. Avsluta");
            System.out.print("Välj ett alternativ: ");

            String choice = scanner.nextLine(); //Läser användarens val

            try {//
                if (choice.equals("1")) {// Läser texten och konverterar till morsekod. Om texten är tom eller innehåller ogiltiga tecken blir det felmeddelande genom catch.
                    System.out.print("Skriv text: ");
                    String text = scanner.nextLine();
                    System.out.println("Morsekod: " + converter.toMorse(text));
                } else if (choice.equals("2")) {//Användaren ska skriva morsekod med mellanslag, sen konverteras raden till engelska. Ogiltiga eller tomma stycken felhanteras
                    System.out.print("Skriv morsekod (med mellanslag mellan bokstäver): ");
                    String morse = scanner.nextLine();
                    System.out.println("Engelsk text: " + converter.toEnglish(morse));
                } else if (choice.equals("3")) {//Vid knapptryck 3 avslutas programmet.
                    System.out.println("Programmet avslutas...");
                    break;
                } else {//Vid giltig knappval visas felmeddelande sen återvänder tillbaka till menyn.
                    System.out.println("Ogiltigt val. Försök igen.");
                }
            } catch (IllegalArgumentException e) {//Tar emot fel från logikklass konverter och visar felmeddelandet
                System.out.println("Fel: " + e.getMessage());
            }
        }

        scanner.close();//Stänger scanner
    }
}
