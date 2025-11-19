import java.util.HashMap; //Importerar Hashmap och map från java
import java.util.Map; //Map är för att koppla ihop nycklar och värden

public class Logikklass { //Klassen för att omvandla text till morsekod

    private static final Map<Character, String> toMorse = new HashMap<>(); //För att översätta bokstav till morsekod
    private static final Map<String, Character> toEnglish = new HashMap<>();//För att översätta morsekod till bokstav

    static { //Statisk kodblock fyller två HashMap med data
        toMorse.put('A', ".-");
        toMorse.put('B', "-...");
        toMorse.put('C', "-.-.");
        toMorse.put('D', "-..");
        toMorse.put('E', ".");
        toMorse.put('F', "..-.");
        toMorse.put('G', "--.");
        toMorse.put('H', "....");
        toMorse.put('I', "..");
        toMorse.put('J', ".---");
        toMorse.put('K', "-.-");
        toMorse.put('L', ".-..");
        toMorse.put('M', "--");
        toMorse.put('N', "-.");
        toMorse.put('O', "---");
        toMorse.put('P', ".--.");
        toMorse.put('Q', "--.-");
        toMorse.put('R', ".-.");
        toMorse.put('S', "...");
        toMorse.put('T', "-");
        toMorse.put('U', "..-");
        toMorse.put('V', "...-");
        toMorse.put('W', ".--");
        toMorse.put('X', "-..-");
        toMorse.put('Y', "-.--");
        toMorse.put('Z', "--..");

        // Skapa omvänd uppslagning
        for (Map.Entry<Character, String> entry : toMorse.entrySet()) { //För varje par i toMorse läggs det till det omvända toEnglish för att inte skriva all data två gånger
            toEnglish.put(entry.getValue(), entry.getKey());
        }
    }

    // Engelska → Morse
    public String toMorse(String text) { //Start på metoden som tar in vanlig text och returnerar morsekod.
        if (text == null || text.isEmpty()) { //Om användaren skriver 0 eller tom text blir det felmeddelande.
            throw new IllegalArgumentException("Texten får inte vara tom!");
        }

        StringBuilder result = new StringBuilder(); //Skapar ett StringBuilder-objekt som används för att bygga upp morsekoden steg för steg.
        for (char c : text.toUpperCase().toCharArray()) { //Loopar igenom varje tecken i texten.
            if (!toMorse.containsKey(c)) {
                throw new IllegalArgumentException("Ogiltigt tecken: " + c);//Om tecken inte finns i listan blir det felmeddelande
            }
            result.append(toMorse.get(c)).append(" "); //Hämtar morsekoden för bokstaven och lägger till den i result följt av ett mellanslag.
        }
        return result.toString().trim();//Avslutar loopen och returnerar hela morsekoden som en sträng.

    }

    // Morse → Engelska
    public String toEnglish(String morse) { //Start på metoden som översätter morsekod till vanlig text.
        if (morse == null || morse.isEmpty()) {//Felmeddelande om användaren försöker skicka in en tom morsekod.
            throw new IllegalArgumentException("Morsekoden får inte vara tom!");
        }

        StringBuilder result = new StringBuilder();
        String[] parts = morse.trim().split(" ");//Skapar en StringBuilder för resultatet och delar i separata bitar.

        for (String code : parts) {//Loopar igenom varje morsekodsdel. Kollar om den finns i listan, om finns, lägger motsvarande bokstav, om inte -felmeddelande.
            if (!toEnglish.containsKey(code)) {
                throw new IllegalArgumentException("Ogiltig morsekod: " + code);
            }
            result.append(toEnglish.get(code));
        }


        return result.toString();//Returnerar hela den översatta texten och avslutar klassen.
    }
}
