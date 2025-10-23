import java.io.ByteArrayOutputStream;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Scanner;
import java.io.PrintStream;
import java.util.Comparator;

public class FrontendTests {
    /**
     * This test simulates loading a song into the system and verifies if the song is correctly
     * stored in the tree structure by checking if it is contained within the tree after
     * execution.
     */
    @Test
    public void frontendTest1 () {
	Tree_Placeholder tree = new Tree_Placeholder();
	Backend_Placeholder backend = new Backend_Placeholder(tree);
        Scanner in = new Scanner(System.in);
        Frontend tester = new Frontend(in, backend);
        
        Song song = new Song("DJ Got Us Fallin' In Love (feat. Pitbull)",
                             "Usher", "atl hip hop", 2010, 120, 86, 66, -3, 8);
        
        tester.processSingleCommand("load tester");
        assertTrue(tree.contains(song));
    }
    /**
     * This test simulates filtering a list of Songs based on energy. 
     * Then it checks if the outputted information matches the expected information.
     */
    @Test
    public void frontendTest2 () {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        
        try {
            System.setOut(new PrintStream(outputStream));
	    Tree_Placeholder tree = new Tree_Placeholder();
            Backend_Placeholder backend = new Backend_Placeholder(tree);
            Scanner in = new Scanner(System.in);
            Frontend tester = new Frontend(in, backend);
            
            tester.processSingleCommand("energy 120");// this way A L I E N S should not be included in the output
            tester.processSingleCommand("show 2");
            
            String output = outputStream.toString().trim();
              String expectedOutput = "BO$$"+"\n" +"Cake By The Ocean"; 
            
            assertEquals(expectedOutput, output);
        } finally {
            System.setOut(originalOut);
        }
    }
    /**
     * This test simulates filtering a list of Songs based on dancebilty. 
     * Then it checks if the outputted information matches the expected information.
     */
    @Test
    public void frontendTest3 () {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        
        try {
            System.setOut(new PrintStream(outputStream));
	    Tree_Placeholder tree = new Tree_Placeholder();
            Backend_Placeholder backend = new Backend_Placeholder(tree);
            Scanner in = new Scanner(System.in);
            Frontend tester = new Frontend(in, backend);
            
            tester.processSingleCommand("danceability 90");
            tester.processSingleCommand("show 3");
            String output = outputStream.toString().trim();
		System.out.println("Test 3 Output: " + output);
            String expectedOutput = "A L I E N S"+ "\n"+"BO$$"+ "\n" +"Cake By The Ocean";
            
            assertEquals(expectedOutput, output);
	    } finally {
            System.setOut(originalOut);
        }
    }

    /**
     * Integration test to verify that the "load songs.csv" command correctly loads the songs.
     * <p>
     * This test simulates loading the CSV file of songs and checks whether the songs are properly loaded by verifying
     * if expected song titles appear after the command is executed.
     */
    @Test
    public void testIntegrationLoadSongs() {
    	// Initialize Tree, Backend, and Frontend objects
    	RBTreeIterable<Song> tree = new RBTreeIterable(); // Tree structure to store and manage songs
    	Backend backend = new Backend(tree); // Backend that interacts with the tree to manage song data
    	Frontend tester = new Frontend(new Scanner(System.in), backend); // Frontend to simulate user commands

    	// Create a comparator to compare songs by their release year
    	Comparator<Song> yearComparator = Comparator.comparingInt(Song::getYear);

    	// Create a song object to verify against the loaded songs
    	Song song = new Song("Baby", "Justin Bieber", "canadian pop", 2010, 65, 86, 73, -5, 11, yearComparator);

    	// Simulate loading the songs from "songs.csv" using the frontend command
    	tester.processSingleCommand("load songs.csv");

    	// Assert that the tree contains the expected song after loading
    	assertTrue(tree.contains(song));
    }

    /**
     * Integration test to verify songs are correctly loaded and retrievable by energy range.
     * <p>
     * This test simulates loading a CSV file of songs and filtering them by the energy 38 to 54.
     * It checks if the correct songs for the energy 38 to 54 are retrieved and displayed.
     */
    @Test
    public void testIntegrationFilterByEnergy() {
        // Redirect output to capture it for assertions
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        try {
            // Initialize Tree, Backend, and Frontend objects
	    RBTreeIterable<Song> tree = new RBTreeIterable();
            Backend backend = new Backend(tree);
            Frontend tester = new Frontend(new Scanner(System.in), backend);

            // Simulate loading songs from CSV file
            tester.processSingleCommand("load songs.csv");
            // Filter songs by year 2020
            tester.processSingleCommand("energy 38 to 54");
            // Display the filtered results
            tester.processSingleCommand("show 2");

            // Capture the output and verify if the expected songs are displayed
            String output = outputStream.toString().trim();
            String expectedOutput = "1+1\nTurning Page";
	    // Assert that the output matches the expected results
            assertEquals(expectedOutput, output);
        } finally {
            // Restore original output stream
            System.setOut(originalOut);
        }
    }


    /**
     * Integration test to verify filtering by danceability outputs the expected songs.
     * <p>
     * This test simulates loading songs and filtering them by danceability.
     * It checks if the songs filtered by danceability are correctly retrieved and displayed.
     */
    @Test
    public void testIntegrationFilterByDanceability() {
        // Redirect output to capture it for assertions
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        try {
            // Initialize Tree, Backend, and Frontend objects
	    RBTreeIterable<Song> tree = new RBTreeIterable();
            Backend backend = new Backend(tree);
            Frontend tester = new Frontend(new Scanner(System.in), backend);

            // Simulate loading songs from CSV file
            tester.processSingleCommand("load songs.csv");
            // Filter songs by loudness 2020
            tester.processSingleCommand("danceability 80");
            // Display the filtered results
            tester.processSingleCommand("show 3");

            // Capture the output and verify if the expected songs are displayed
            String output = outputStream.toString().trim();
            String expectedOutput = "Talk (feat. Disclosure)\nBad Liar\nHands To Myself";
            // Assert that the output matches the expected results
            assertEquals(expectedOutput, output);
        } finally {
            // Restore original output stream
            System.setOut(originalOut);
        }
    }

    /**
     * Integration test to verify filtering by both energy and danceability.
     * <p>
     * This test simulates loading songs, applying both the energy and danceability filters  in  sequence.
     * It checks if the system correctly filters songs by both energy and danceability, and if the correct songs are displayed.
     */
    @Test
    public void testIntegrationFilterByEnergyAndDanceability() {
        // Redirect output to capture it for assertions
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        try {
            // Initialize Tree, Backend, and Frontend objects
	    RBTreeIterable<Song> tree = new RBTreeIterable();
            Backend backend = new Backend(tree);
            Frontend tester = new Frontend(new Scanner(System.in), backend);

            // Simulate loading songs from CSV file
            tester.processSingleCommand("load songs.csv");
            // Filter songs by energy 70
            tester.processSingleCommand("energy 70");
            // Filter songs by danceability 90
            tester.processSingleCommand("danceability 90");
            // Display the filtered results
            tester.processSingleCommand("show 3");

            // Capture the output and verify if the expected songs are displayed
            String output = outputStream.toString().trim();
            String expectedOutput = "Bad Liar\nDrip (feat. Migos)\nAnaconda"; // Expected filtered songs
            // Assert that the output matches the expected results
            assertEquals(expectedOutput, output, "The songs should be filtered by both energy 70 and danceability 90.");
        } finally {
            // Restore original output stream
            System.setOut(originalOut);
        }
    }

    /**
     * Integration test to verify retrieving the five most recent songs.
     * <p>
     * This test simulates loading songs and retrieves the five most recent songs.
     * It checks if the system displays the expected recent songs.
     */
    @Test
    public void testIntegrationFiveMostRecent() {
        // Redirect output to capture it for assertions
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        try {
            // Initialize Tree, Backend, and Frontend objects
	    RBTreeIterable<Song> tree = new RBTreeIterable();
            Backend backend = new Backend(tree);
            Frontend tester = new Frontend(new Scanner(System.in), backend);

            // Simulate loading songs from CSV file
            tester.processSingleCommand("load songs.csv");
            // Retrieve the five most recent songs
            tester.processSingleCommand("show most recent");

            // Capture the output and check if the expected song is present
            String output = outputStream.toString().trim();
	    String expectedOutput = "Million Years Ago\nStart\nNot About Angels\nSay Something\nBeautiful Birds (feat. Birdy)"; // Expected filtered songs
            // Assert that at least one of the danceable songs (e.g., "BO$$") is present in the output
            assertEquals(expectedOutput,output);
        } finally {
            // Restore original output stream
            System.setOut(originalOut);
        }
    }

}

