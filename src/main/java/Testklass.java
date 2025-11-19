// Importerar JUnit:s Test-annotation för att markera testmetoder
import org.junit.Test;

// Importerar JUnit:s assert-metoder för att jämföra förväntat och faktiskt resultat
import static org.junit.Assert.*;

// Importerar klasser för att kunna simulera användarinmatning och fånga konsolutskrift
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class Testklass { // Testklass för både logik och main-metod

    // --- TESTER AV LOGIKKLASS ---

    @Test // Markerar en testmetod
    public void testToMorse_SOS() {
        Logikklass lk = new Logikklass();            // Skapar ett Logikklass-objekt
        assertEquals("... --- ...",                 // Förväntat resultat
                lk.toMorse("SOS"));            // Faktiskt resultat från metoden
    }

    @Test
    public void testToEnglish_SOS() {
        Logikklass lk = new Logikklass();            // Skapar ett Logikklass-objekt
        assertEquals("SOS",                         // Förväntat resultat
                lk.toEnglish("... --- ..."));  // Faktiskt resultat från metoden
    }

    @Test
    public void testToMorse_InvalidCharacter() {
        Logikklass lk = new Logikklass();            // Skapar objekt

        try {                                        // Testar en metod som ska kasta undantag
            lk.toMorse("Hej!");                      // Ogiltigt tecken (!) → ska kasta fel
            fail("Förväntade IllegalArgumentException"); // Om inget fel kastas → testet ska misslyckas
        } catch (IllegalArgumentException e) {       // Fångar förväntat undantag
            assertTrue(e.getMessage()                // Kontrollerar felmeddelandet
                    .contains("Ogiltigt tecken"));
        }
    }

    @Test
    public void testToEnglish_EmptyString() {
        Logikklass lk = new Logikklass();             // Skapar objekt

        try {
            lk.toEnglish("");                         // Tom morsekod → ska kasta fel
            fail("Förväntade IllegalArgumentException"); // Misslyckas om inget fel kastas
        } catch (IllegalArgumentException e) {
            assertEquals("Morsekoden får inte vara tom!", // Jämför exakt felmeddelande
                    e.getMessage());
        }
    }

    // --- TEST AV MAINKLASS (simulerar användare) ---

    @Test
    public void testMain_TextTillMorse() {
        String input = "1\nSOS\n3\n";                 // Simulerad inmatning:
        // 1 → välj "text till morse"
        // SOS → texten
        // 3 → avsluta programmet

        System.setIn(new ByteArrayInputStream(        // Byter System.in till vår egen input
                input.getBytes()));

        ByteArrayOutputStream output = new            // Skapar egen output-ström
                ByteArrayOutputStream();

        System.setOut(new PrintStream(output));       // Byter System.out till vår egen stream

        Mainklass.main(null);                         // Kör main-metoden

        String result = output.toString();            // Lägger resultatet i en sträng

        assertTrue(result.contains("... --- ..."));   // Kollar att morsekoden syns i utskriften
    }
}


