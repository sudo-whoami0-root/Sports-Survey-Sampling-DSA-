package edu.iastate.cs2280.hw1;

import java.io.FileNotFoundException;
import java.text.ParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Performs simulations over the neighborhood grid.
 *
 * @author
 */
public class Neighborhood {
    /**
     * Updates the grid by calculating the next state of each household in the grid.
     * Each household in the old grid determines its new state and updates the
     * corresponding position in the new grid.
     *
     * @param oldGrid      the current state of the neighborhood grid (old grid)
     * @param newGrid      the updated state of the neighborhood grid (new grid)
     * @param currentMonth the current month of the simulation, used for household updates
     */
    public static void updateGrid(NeighborhoodGrid oldGrid, NeighborhoodGrid newGrid, int currentMonth) {
        int size = oldGrid.getSize();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {

                newGrid.grid[row][col] = oldGrid.grid[row][col].next(newGrid, currentMonth);
            }
        }
    }

    /**
     * The main method serves as the entry point for the simulation of neighborhood sports preferences.
     * It allows users to initialize grids (randomly or from a file), set the duration of the simulation,
     * and view the evolution of the grid over time.
     *
     * @param args command-line arguments passed to the application
     * @throws FileNotFoundException  if the specified file for grid input is not found
     * @throws ParseException         if there is an error in parsing the input file for the grid
     * @throws InputMismatchException if user input does not match the expected input type
     */
    public static void main(String[] args) throws FileNotFoundException, ParseException, InputMismatchException {
        System.out.println("Neighborhood Sports Preferences");
        System.out.println("===============================");
        System.out.println("Keys: 1 (random grid); 2 (file input); 3 (exit)");
        Scanner scan = new Scanner(System.in);

        int simulationNum = 0;


        while(true){
            int choice = scan.nextInt();
            if(choice == 3){
                break;
            }

            NeighborhoodGrid grid;
            int months;

            if(choice == 1){
                System.out.println("Random grid");
                System.out.println("Enter grid width: ");
                int size = scan.nextInt();
                grid = new NeighborhoodGrid(size);
                grid.randomInit();
                System.out.println("Enter the number of months: ");
                months = scan.nextInt();
            } else if(choice == 2){
                System.out.println("File input");
                System.out.println("Enter file name: ");
                String filename = scan.next();
                grid = new NeighborhoodGrid(filename);
                System.out.println("Enter number of months: ");
                months = scan.nextInt();
            } else {
                System.out.println("Choice invalid, enter again");
                continue;
            }

            System.out.println("\nInitial Grid:\n");
            System.out.print(grid.toString());

            for(int month = 1 ; month <= months; month++){
                NeighborhoodGrid next = new NeighborhoodGrid(grid.getSize());
                updateGrid(grid, next, month-1);
                System.out.println("\nUpdated grid for " + month+ ":\n");
                System.out.println(next.toString());
                grid = next;

            }

            System.out.println("\nFinal grid:\n");
            System.out.print(grid.toString());
            simulationNum++;


        }
        scan.close();

    }

}
