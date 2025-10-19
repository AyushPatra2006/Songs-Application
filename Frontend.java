import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
public class Frontend implements FrontendInterface{
//public Frontend(Scanner in, BackendInterface backend)
    // Your constructor must have the signature above. This class must rely
    // only on the provided Scanner to read input from the user, and must
    // use the provided BackendInterface reference to compute the results
    // of a command requested by the user.
    private java.util.Scanner in;
    private BackendInterface backend;
    private boolean commandStatus = true;
    private List<String> songs;
    private String commandLine;
    public Frontend(Scanner in, BackendInterface backend){
        this.in = in;
        this.backend = backend;
        this.songs = new ArrayList<>();
        this.commandLine = null;

    }
    /**
     * Displays instructions for the syntax of user commands.  And then 
     * repeatedly gives the user an opportunity to issue new commands until
     * they enter "quit".  Uses the evaluateSingleCommand method below to
     * parse and run each command entered by the user.  If the backend ever
     * throws any exceptions, they should be caught here and reported to the
     * user.  The user should then continue to be able to issue subsequent
     * commands until they enter "quit".  This method must use the scanner
     * passed into the constructor to read commands input by the user.
     */
    @Override
    public void runCommandLoop(){
        showCommandInstructions();
        while (commandStatus) {
            System.out.println("Enter CommandLine:");
            commandLine = in.nextLine();
            try {
		processSingleCommand(commandLine);
	    } catch (IndexOutOfBoundsException e) {
        	System.out.println("An error occurred while processing your command: index out of bounds.");
            } catch (NumberFormatException e) {
        	System.out.println("Invalid number format. Please enter valid input.");
            } catch (Exception e) {
            	System.out.println("Unexpected error: " + e.getMessage());
            }
        }

    }
    /**
     * Displays instructions for the user to understand the syntax of commands
     * that they are able to enter.  This should be displayed once from the
     * command loop, before the first user command is read in, and then later
        * in response to the user entering the command: help.
        * 
        * The lowercase words in the following examples are keywords that the 
        * user must match exactly in their commands, while the upper case words
        * are placeholders for arguments that the user can specify.  The following
        * are examples of valid command syntax that your frontend should be able
        * to handle correctly.
        * 
        * load FILEPATH
        * energy MAX
        * energy MIN to MAX
        * danceability MIN 
        * show MAX_COUNT
        * show most recent
        * help
        * quit
        */
        @Override
        public void showCommandInstructions(){
            System.out.println("Command Line instructions:");
            System.out.println(" load FILEPATH                - Load data from a file\n" + 
                            " energy MAX                   - Filter data by a specific energy.\n" + 
                            " energy MIN to MAX            - Filter data by specific energy range\n" + 
                            " danceability MIN             - Filter data by specific danceablity\n" + 
                            " show MAX_COUNT               - Show up to MAX_COUNT results\n" + 
                            " show most recent             - Show the most recent Results\n" + 
                            " help                         - Display commands \n" + 
                            " quit                         - End program");
        }

        /**
         * This method takes a command entered by the user as input. It parses
         * that command to determine what kind of command it is, and then makes
         * use of the backend (which was passed to the constructor) to update the
         * state of that backend.  When a show or help command is issued, this
         * method prints the appropriate results to standard out.  When a command 
         * does not follow the syntax rules described above, this method should 
         * print out an error message that describes at least one defect in the 
         * syntax of the provided command argument.
         * 
         * Some notes on the expected behavior of the different commands:
         *     load: results in backend loading data from specified path
         *     energy: updates backend's range of songs to return
         *                 should not result in any songs being displayed
         *     danceability: updates backend's filter threshold
         *                   should not result in any songs being displayed
         *     show: displays list of songs with currently set thresholds
         *           MAX_COUNT: argument limits the number of song titles displayed
         *           to the first MAX_COUNT in the list returned from backend
         *           most recent: argument displays results returned from the
         *           backend's fiveMost method
         *     help: displays command instructions
         *     quit: ends this program (handled by runCommandLoop method above)
         *           (do NOT use System.exit(), as this will interfere with tests)
         */
        public void processSingleCommand(String command){
            String[] parts = command.split("\\s+");
            String key = parts[0];
            switch (key) {
                case "load":
                    loadHelper(parts);
		    break;
                case "energy":
                    energyHelper(parts);
		    break;
                case "danceability":
		    danceabilityHelper(parts);
                    break;
                case "show":
		    showHelper(parts);
                    break;
                case "help":
                    showCommandInstructions();
                    break;
                case "quit":
                    commandStatus = false;
                    break;    
                default:
                    System.out.println("Unknown command");
                    break;
            }
        }
	private void loadHelper(String[] parts){
	    if(parts.length == 2){
        	try{
                    backend.readData(parts[1]);
                }catch (IOException e){
                    System.out.println("Not a valid input");
                }
            }
	}
	private void energyHelper(String [] parts){
	    try{
	    	if(parts.length == 2){
                    String maxStr = parts[1];
		    if(maxStr.matches("\\d+")){
		    	int max = Integer.parseInt(maxStr);
                    	if(0 <= max){
                            songs = backend.getAndSetRange(0,max);
                    	} else{
                            System.out.println("invalid Input");
                    	}
	            }else{
		    	System.out.println("Invalid input: max must be a non-negative integer.");
		    }
                }else if(parts.length == 3 ){
		    String minStr = parts[1];
        	    String maxStr = parts[2];
		    if(minStr.matches("\\d+") && maxStr.matches("\\d+")){
                    	int min = Integer.parseInt(parts[1]);
           	    	int max = Integer.parseInt(parts[2]);
                    	if(min <= max){
                            songs = backend.getAndSetRange(min,max);
                    	}else{
                    	    System.out.println("invalid Input");
                    	}
		    }else{
		        System.out.println("Invalid input: min and max must be non-negative integers.");
		    }
            	}else{
                    System.out.println("Invalid input");
            	}
	   } catch (NumberFormatException e) {
        	System.out.println("Syntax error: min and max values must be numeric.");
    	   }
	}
	private void danceabilityHelper(String [] parts){
	    if(parts.length == 2){
                Integer threshold = Integer.parseInt(parts[1]);
                songs = backend.applyAndSetFilter(threshold);
            }
	}
	private void showHelper(String [] parts){
	    try {
	   	if(parts.length==2){
            	    int max = Integer.parseInt(parts[1]); 
            	    if(max >= 0){
                    	stringCoverter(songs, max);
            	    }else {
            	    	System.out.println("Invalid Input");
            	    }
            	}else if(parts.length == 3){
                    stringCoverter(backend.fiveMost(),5);
            	}
	    catch (NumberFormatException e) {
        	System.out.println("Syntax error: Please enter a valid number for max.");
        	System.out.println("Example: show 5");
   	    }
	}
    	private void stringCoverter(List songs, int max){
		if (songs.isEmpty()) {
        		System.out.println("No songs available.");
        		return;
    		}
        	int limit = Math.min(max, songs.size());
		for(int i = 0;  i<max;i++){
            		System.out.println(songs.get(i));
        	}
    	}
    
}
