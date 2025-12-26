package edu.iastate.cs2280.hw1;

/**
 * implements football rules and logic to determine household after month conversion
 * @Author Aariv Patel
 */
public class Football extends SportsHouseholds {
    /**
     * instance fields are inherited from the superclass and passed down the class
     * @param grid neighborhood grid
     * @param row row position
     * @param col column position
     * @param interest determined interest
     */
    Football(NeighborhoodGrid grid, int row, int col, int interest){
        super(grid, row, col, interest);
    }

    /**
     * shows current household preference
     * @return FOOTBALL
     */
    @Override
    public Sports getPreference() {
        return Sports.FOOTBALL;
    }
    /**
     * based on rules specified in the project description, the return type will change based on the influence of other household sports neighboring the current household in the next month
     * @param newGrid the updated neighborhood grid for the upcoming simulation step
     * @param month   the current month of the simulation, potentially influencing the household's state
     * @return new sport objects
     */
    @Override
    public Household next(NeighborhoodGrid newGrid, int month) {
        int baseballCounter = 0;
        int basketballCounter = 0;
        int footballCounter = 0;
        boolean hasNothing = false;
        boolean hasEverything = false;

        for (int r = row - 1; r <= row + 1; r++) {
            for (int c = column - 1; c <= column + 1; c++) {
                if (neighborhoodGrid.inBounds(r, c)) {
                    Household neighbor = neighborhoodGrid.getCurrentHousehold(r, c);
                    Sports p = neighbor.getPreference();
                    switch (p) {
                        case BASEBALL:   baseballCounter++;   break;
                        case BASKETBALL: basketballCounter++; break;
                        case FOOTBALL:   footballCounter++;   break;
                        case NOTHING:    hasNothing = true;   break;
                        case EVERYTHING: hasEverything = true;break;
                        default: break;
                    }
                }
            }
        }

        boolean aprMayJun = (month >= 3 && month <= 5);

        if (aprMayJun && (hasNothing || hasEverything)) {
            int newInterest = Math.min(interestLevel + 1, MAX_INTEREST);
            return new Football(newGrid, row, column, newInterest);
        }

        if (interestLevel >= MAX_INTEREST) {
            return new Nothing(newGrid, row, column);
        }

        if ((baseballCounter + basketballCounter + footballCounter) > 7) {
            return new Everything(newGrid, row, column);
        }

        if (basketballCounter > 3) {
            return new Basketball(newGrid, row, column, 0);
        }

        if (footballCounter < 2) {
            return new Baseball(newGrid, row, column, 0);
        }

        int incInterest = Math.min(interestLevel + 1, MAX_INTEREST);
        return new Football(newGrid, row, column, incInterest);
    }

    /**
     * converts object into grid format
     * @return F#
     */
    @Override
    public String toString() {
        return "F" + interestLevel + " ";
    }
}