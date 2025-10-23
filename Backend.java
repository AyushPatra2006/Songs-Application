import java.io.*;
import java.util.*;
public class Backend implements BackendInterface {
    private IterableSortedCollection<Song> tree;
    private Integer lowVal = null;
    private Integer highVal = null;
    private Integer danceabilityVal = null;
    public Backend(IterableSortedCollection<Song> tree) {
    this.tree = tree;
    }
    // Your constructor must have the signature above. All methods below must
    // use the provided tree to store, sort, and iterate through songs. This
    // will enable you to create some tests that use the placeholder tree, and
    // others that make use of a working tree, depending on what is passed
    // into this constructor.

    /**
     * Loads data from the .csv file referenced by filename.  You can rely
     * on the exact headers found in the provided songs.csv, but you should
     * not rely on them always being presented in this order or on there
     * not being additional columns describing other song qualities.
     * After reading songs from the file, the songs are inserted into
     * the tree passed to this backend' constructor.  Don't forget to
     * create a Comparator to pass to the constructor for each Song object that
     * you create.  This will be used to store these songs in order within your
     * tree, and to retrieve them by energy range in the getRange method.
     * @param filename is the name of the csv file to load data from
     * @throws IOException when there is trouble finding/reading file
     */
    public void readData(String filename) throws IOException {

    	BufferedReader songRead = new BufferedReader(new FileReader(filename)); //Create new buffered reader

    	String line = songRead.readLine(); //Set the value for line 

	line = songRead.readLine();  //Skip the header

	Comparator<Song> energyComparator = (e1, e2) -> Integer.compare(e1.getEnergy(), e2.getEnergy()); //create comparator

	try {
	
        while(line != null) { //while loop for each line in songs.csv

		int year = 0;
		
		int bpm = 0;

		int energy = 0;

		int danceability = 0;

		int loudness = 0;

		int liveness = 0;

		String[] values = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1); //Use regex to split the line by commas and ""

        	String title = values[0].replace("\"", "");

        	String artist = values[1];

        	String genre = values[2];

		try {
        	 year = Integer.parseInt(values[3]);
		} catch (NullPointerException | NumberFormatException e) {
		 year = 0;
		}

		try {
        	 bpm = Integer.parseInt(values[4]);
		} catch (NullPointerException | NumberFormatException e) {
		 bpm = 0;
		}

		try {
        	energy = Integer.parseInt(values[5]);
		} catch (NullPointerException | NumberFormatException e) {
		 energy = 0;
		}

		try {
        	danceability = Integer.parseInt(values[6]);
		} catch (NullPointerException | NumberFormatException e) {
		 danceability = 0;
		}

		try {
        	loudness = Integer.parseInt(values[7]);
		} catch (NullPointerException | NumberFormatException e) {
		 loudness = 0;
		}
		try {
        	liveness = Integer.parseInt(values[8]);
		} catch (NullPointerException | NumberFormatException e) {
		 liveness = 0;
		}


        tree.insert(new Song(title, artist, genre, year, bpm, energy, danceability, loudness, liveness, energyComparator));

	line = songRead.readLine(); // next line

        }
	
	} catch (IOException e) {
		System.err.println("Error accessing data: " + e.getMessage());
	}

	songRead.close(); //close buffered reader
    }

    /**
     * Retrieves a list of song titles from the tree passed to the contructor.
     * The songs should be ordered by the songs' energy, and fall within
     * the specified range of energy values.  This energy range will
     * also be used by future calls to filterSongs and getFiveMost.
     *
     * If a danceability filter has been set using the filterSongs method
     * below, then only songs that pass that filter should be included in the
     * list of titles returned by this method.
     *
     * When null is passed as either the low or high argument to this method,
     * that end of the range is understood to be unbounded.  For example, a
     * null argument for the hight parameter means that there is no maximum
     * energy to include in the returned list.
     *
     * @param low is the minimum energy of songs in the returned list
     * @param high is the maximum energy of songs in the returned list
     * @return List of titles for all songs from low to high that pass any
     *     set filter, or an empty list when no such songs can be found
     */
    public List<String> getAndSetRange(Integer low, Integer high) {
        List<String> energy = new ArrayList<>();
	this.lowVal = low;
	this.highVal = high;
	
	for(Song s : tree) { //

	    if((low == null || s.getEnergy() >= low) && (high == null || s.getEnergy() <= high)) {
 
		if(danceabilityVal == null) {//check if dacaeability has been set
		    energy.add(s.getTitle());

		} else if(s.getDanceability() > danceabilityVal) {
		energy.add(s.getTitle());
		}
	    }
	}
	return energy;
    }

    /**
     * Retrieves a list of song titles that have a danceability that is
     * larger than the specified threshold.  Similar to the getRange
     * method: this list of song titles should be ordered by the songs'
     * energy, and should only include songs that fall within the specified
     * range of energy values that was established by the most recent call
     * to getRange.  If getRange has not previously been called, then no low
     * or high energy bound should be used.  The filter set by this method
     * will be used by future calls to the getRange and fiveMost methods.
     *
     * When null is passed as the threshold to this method, then no
     * danceability threshold should be used.  This clears the filter.
     *
     * @param threshold filters returned song titles to only include songs that
     *     have a danceability that is larger than this threshold.
     * @return List of titles for songs that meet this filter requirement and
     *     are within any previously set energy range, or an empty list
     *     when no such songs can be found
     */
    public List<String> applyAndSetFilter(Integer threshold) {
	List<String> danceability = new ArrayList<>();
	if(threshold != null) {
	    this.danceabilityVal = threshold;
	} else {
	  this.danceabilityVal = null;
	}

	for(Song s : tree) {

	    if(threshold == null || s.getDanceability() > threshold) {

		if((lowVal == null || s.getEnergy() >= lowVal) && (highVal == null || s.getEnergy() <= highVal)) {//check if range has been set

		    danceability.add(s.getTitle());
		}
	    }
	}
	return danceability;
    }

    /**
     * This method returns a list of song titles representing the five
     * most recent songs that both fall within any attribute range specified
     * by the most recent call to getRange, and conform to any filter set by
     * the most recent call to filteredSongs.  The order of the song titles
     * in this returned list is up to you.
     *
     * If fewer than five such songs exist, return all of them.  And return an
     * empty list when there are no such songs.
     *
     * @return List of five most recent song titles
     */
    public List<String> fiveMost() {
	int count = 0;
	List<String> fiveMostRecent = new ArrayList<>();
	for(Song s : tree) {

            if(danceabilityVal == null || s.getDanceability() > danceabilityVal) { //check if danceability has been set

                if((lowVal == null || s.getEnergy() >= lowVal) && (highVal == null || s.getEnergy() <= highVal)) { //check if range has been set

		fiveMostRecent.add(s.getTitle());
		count++;
		if(count == 5) break; //break the loop when fiveMost is about to exceed 5

                }
            }
        }
	return fiveMostRecent;
    }
}
