package edu.iastate.cs2280.hw1;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.text.ParseException;
import java.util.Random;
import java.util.Scanner;
import java.util.*;

/**
 * NeighborhoodGrid refers to the households' layout for each simulation.
 * It is a square grid [size X size].
 *
 * @author
 */
public class NeighborhoodGrid {
    /**
     * Represents the size of the neighborhood grid.
     */
    private final int size;
    /**
     * A 2D grid representing a neighborhood where each cell is occupied by a household.
     * Each the rows and columns define the position of a household within the neighborhood.
     */
    public Household[][] grid;



    /**
     * Constructs a NeighborhoodGrid by reading household data from an input file.
     * Each square in the grid corresponds to a household defined by a specific letter
     * and (if applicable) a passion level.
     *
     * @param inputFileName the name of the file that contains the household data
     *                      used to populate the grid
     * @throws FileNotFoundException if the specified file does not exist or cannot be opened
     * @throws ParseException        if the data in the file is not in the expected format or
     *                               contains invalid household specifications
     */
    public NeighborhoodGrid(String inputFileName) throws FileNotFoundException, ParseException {
        Scanner sc = new Scanner(new File(inputFileName));


        ArrayList<String[]> rows = new ArrayList<>();
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] toks = line.split("\\s+");
            rows.add(toks);
        }
        sc.close();

        if (rows.isEmpty()) {
            throw new ParseException("Input file is empty or has no valid rows.", 0);
        }


        int n = rows.get(0).length;
        if (n <= 0) {
            throw new ParseException("First row has no tokens.", 0);
        }
        for (int r = 1; r < rows.size(); r++) {
            if (rows.get(r).length != n) {
                throw new ParseException("Row " + r + " has " + rows.get(r).length + " tokens; expected " + n + ".", r);
            }
        }
        if (rows.size() != n) {
            throw new ParseException("Grid must be square: found " + rows.size() + " rows but " + n + " columns.", 0);
        }

        this.size = n;
        this.grid = new Household[n][n];


        for (int r = 0; r < n; r++) {
            String[] toks = rows.get(r);
            for (int c = 0; c < n; c++) {
                this.grid[r][c] = convert(toks[c], r, c);
            }
        }
    }


    private Household convert(String input, int row, int col) throws ParseException {
        if (input == null) {
            throw new ParseException("Null token at (" + row + "," + col + ")", 0);
        }
        String token = input.trim();
        if (token.isEmpty()) {
            throw new ParseException("Empty token at (" + row + "," + col + ")", 0);
        }

        char ch = Character.toUpperCase(token.charAt(0));


        java.util.function.IntSupplier parseInterest = () -> {
            if (token.length() != 2 || !Character.isDigit(token.charAt(1))) {
                throw new RuntimeException("Invalid interest for token '" + token + "' at (" + row + "," + col + ")");
            }
            int val = token.charAt(1) - '0';
            if (val < 0 || val > Household.MAX_INTEREST) {
                throw new RuntimeException("Interest " + val + " out of range 0.." + Household.MAX_INTEREST + " for token '" + token + "' at (" + row + "," + col + ")");
            }
            return val;
        };

        try {
            switch (ch) {
                case 'A':
                    return new Baseball(this, row, col, parseInterest.getAsInt());
                case 'B':
                    return new Basketball(this, row, col, parseInterest.getAsInt());
                case 'F':
                    return new Football(this, row, col, parseInterest.getAsInt());
                case 'R':
                    return new Rugby(this, row, col, parseInterest.getAsInt());
                case 'S':
                    return new Soccer(this, row, col, parseInterest.getAsInt());
                case 'E':
                    if (token.length() != 1) {
                        throw new ParseException("Everything token must be 'E' at (" + row + "," + col + ")", 0);
                    }
                    return new Everything(this, row, col);
                case 'N':
                    if (token.length() != 1) {
                        throw new ParseException("Nothing token must be 'N' at (" + row + "," + col + ")", 0);
                    }
                    return new Nothing(this, row, col);
                default:
                    throw new ParseException("Unknown household type '" + ch + "' at (" + row + "," + col + ")", 0);
            }
        } catch (RuntimeException re) {

            throw new ParseException(re.getMessage(), 0);
        }
    }

    /**
     * Constructs a NeighborhoodGrid of a specified size.
     * If the provided size is greater than zero, it initializes an empty grid of the
     * specified dimensions. Otherwise, it throws an IllegalArgumentException.
     *
     * @param size the size of the grid (number of rows and columns). Must be greater than 0.
     * @throws IllegalArgumentException if the size is not greater than 0.
     */
    public NeighborhoodGrid(int size) {
        this.size = size;
        if (size > 0) {
            grid = new Household[size][size];
        } else {
            throw new IllegalArgumentException("Width must be > 0");
        }
    }

    /**
     * Retrieves the size of the neighborhood grid.
     *
     * @return the size of the grid, representing the number of rows and columns.
     */
    public int getSize() {
        return size;
    }


    /**
     * boolean function to check if the grid iteration is still in bounds
     * @author Aariv Patel
     */

    public boolean inBounds(int row, int col){
        return row >= 0 && row < grid.length && col >= 0 && col < grid[0].length;
    }

    /**
     * returns the household in the current cell
     * @author Aariv Patel
     */

    public Household getCurrentHousehold(int row, int col){
        if(inBounds(row, col)){
            return grid[row][col];
        }
        return null;
    }


    /**
     * Randomly initializes the grid of the NeighborhoodGrid instance with various household types.
     * Each cell in the grid is assigned one of the household types (Basketball, Football, Baseball,
     * Soccer, Everything, Nothing, or Rugby) based on a random selection.
     */
    public void randomInit() {
        Random rand = new Random();
        String[] Sports = {"Baseball", "Basketball", "Football", "Everything", "Nothing", "Rugby", "Soccer"};

        for(int row = 0; row < size; row++){
            for(int col = 0; col < size; col++){
                int index = rand.nextInt(Sports.length);
                String sport = Sports[index];
                Household h;
                switch(sport){
                    case "Baseball":
                        int interest = rand.nextInt(Household.MAX_INTEREST+1);
                        h = new Baseball(this, row, col, interest);
                        break;
                    case "Basketball":
                        int interest2 = rand.nextInt(Household.MAX_INTEREST+1);
                        h = new Basketball(this, row, col, interest2);
                        break;

                    case "Football":
                        int interest3 = rand.nextInt(Household.MAX_INTEREST+1);
                        h = new Football(this, row, col, interest3);
                        break;

                    case "Everything":
                        h = new Everything(this, row, col);
                        break;
                    case "Nothing":
                        h = new Nothing(this, row, col);
                        break;
                    case "Rugby":
                        int interest4 = rand.nextInt(Household.MAX_INTEREST+1);
                        h = new Rugby(this, row, col, interest4);
                        break;
                    case "Soccer":
                        int interest5 = rand.nextInt(Household.MAX_INTEREST+1);
                        h = new Soccer(this, row, col, interest5);
                        break;

                        default:
                            h = null;
                            break;




                }
                grid[row][col] = h;
            }
        }
    }

    /**
     * Output the Neighborhood grid.
     * For each square, output the letter associated with the household occupying the square.
     * If the household is interested in a sport, output the interest level in that sport followed
     * by a blank space. Otherwise, output two blank spaces after the letter. One of the blank space
     * is part of toString() implementation of the households
     *
     * @return String
     */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for(int row = 0; row < size; row++){
            for(int col = 0; col < size; col++){
                sb.append(grid[row][col].toString());
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    /**
     * Write the Neighborhood grid to a file.
     *
     * @param outputFileName
     * @throws FileNotFoundException
     */
    public void write(String outputFileName) throws FileNotFoundException {
        try(PrintWriter out = new PrintWriter(outputFileName)){
            out.print(this.toString());
        }
    }
}
