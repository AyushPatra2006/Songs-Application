import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import java.util.List;
public class BackendTests {
    //Place holder is hardcoded. Can't have more than 4 song objects.
    // 3 Hardcoded song objects (A L I E N S, BO$$, Cake By The Ocean) and adds the last song of the csv (Kills You Slowly) when read data is called.
    IterableSortedCollection<Song> songTree = new Tree_Placeholder();
    
    // Checks to see if getAndSetRange works as inteded
    @Test
    void backendTest1() throws IOException {
        Backend backend1 = new Backend(songTree);
        backend1.readData("songs.csv");
        List<String> result = backend1.getAndSetRange(80, 90);
        assertNotNull(result, "Result should not be null"); //makes sure its not null
        assertFalse(result.isEmpty(), "Result should have songs"); //makes sure its not empty
        assertFalse(result.contains("Cake By The Ocean")); //Checks for an element outside the range
	assertTrue(result.contains("A L I E N S")); //Checks for an element between 80 and 90 energy
    }

    // Checks to see if applyAndSetFilter works as inteded.
    @Test
    void backendTest2() throws IOException {
        Backend backend2 = new Backend(songTree);
        backend2.readData("songs.csv");
        List<String> result = backend2.applyAndSetFilter(70);
	assertNotNull(result, "Result should not be null"); //makes sure its not null
        assertFalse(result.isEmpty(), "Result should have songs"); //makes sure its not empty
	assertFalse(result.contains("A L I E N S")); //Checks for an element outside the range
        assertTrue(result.contains("BO$$")); //Checks for an element between 80 and 90 energy
    }
    // Chekcs to see if fiveMost works as inteded
    @Test
    void backendTest3() throws IOException {
        Backend backend3 = new Backend(songTree);
        backend3.readData("songs.csv");
        backend3.getAndSetRange(80, 90); //Returns BO$$ and A L I E N S
        backend3.applyAndSetFilter(70); // Returns BO$$
        List<String> result = backend3.fiveMost();
	assertNotNull(result, "Result should not be null"); //makes sure its not null
        assertFalse(result.isEmpty(), "Result should have songs"); //makes sure its not empty
        assertFalse(result.contains("A L I E N S")); //Checks for an element that is not in fiveMost
        assertTrue(result.contains("BO$$")); //Checks for the only element that should be in fiveMost
    }
}
