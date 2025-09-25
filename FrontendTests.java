import java.io.ByteArrayOutputStream;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Scanner;
import java.io.PrintStream;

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





}
