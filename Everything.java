package edu.iastate.cs2280.hw1;

/**
 * implemenation of everything class with implemented rules for next month conversion
 * @Author Aariv Patel
 */
public class Everything extends Household {
    /**
     * no interest level needed for everything classes, instance fields inherited from superclass
     * @param grid Neighborhood grid
     * @param row current row position
     * @param col current column position
     */
    public Everything(NeighborhoodGrid grid, int row, int col) {
        super(grid, row, col);
    }

    /**
     * Returns current household preference
     * @return EVERYTHING
     */
    @Override
    public Sports getPreference() {
        return Sports.EVERYTHING;
    }

    /**
     * based on rules specified in the project description, the return type will change based on the influence of other household sports neighboring the current household in the next month
     * @param newGrid the updated neighborhood grid for the upcoming simulation step
     * @param month   the current month of the simulation, potentially influencing the household's state
     * @return new sport objects
     */
    @Override
    public Household next(NeighborhoodGrid newGrid, int month) {
        int soccerCounter = 0;
        int footballCounter = 0;
        int nothingCounter = 0;
        int rugbyCounter = 0;
        int everythingCounter = 0;

        for (int r = row - 1; r <= row + 1; r++) {
            for (int c = column - 1; c <= column + 1; c++) {
                if (neighborhoodGrid.inBounds(r, c)) {
                    Household neighbor = neighborhoodGrid.getCurrentHousehold(r, c);
                    Sports preference = neighbor.getPreference();
                    switch (preference) {
                        case SOCCER:     soccerCounter++;     break;
                        case FOOTBALL:   footballCounter++;   break;
                        case NOTHING:    nothingCounter++;    break;
                        case RUGBY:      rugbyCounter++;      break;
                        case EVERYTHING: everythingCounter++; break;
                        default: break;
                    }
                }
            }
        }

        if (footballCounter > 3) {
            return new Football(newGrid, row, column, 0);
        }
        if ((everythingCounter == 0 && soccerCounter >= 3) || (everythingCounter > 0 && soccerCounter >= (everythingCounter * 3))) {
            return new Soccer(newGrid, row, column, 3);
        }
        if (nothingCounter < (soccerCounter + footballCounter)) {
            return new Basketball(newGrid, row, column, 2);
        }
        if (rugbyCounter > everythingCounter) {
            return new Rugby(newGrid, row, column, 0);
        }
        return new Everything(newGrid, row, column);
    }

    /**
     * format object into grid format
     * @return E#
     */
    @Override
    public String toString() {
        return "E" + "  ";
    }
}