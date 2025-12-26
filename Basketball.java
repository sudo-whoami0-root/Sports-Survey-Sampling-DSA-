package edu.iastate.cs2280.hw1;

/**
 * Basketball rule implementation class
 * @author Aariv Patel
 */
public class Basketball extends SportsHouseholds{
    /**
     * Brings instance fields from superclass into subclass Basketball
     * @param grid neighborhood grid
     * @param row current row position
     * @param col current column position
     * @param interest determined interest rate
     */
    Basketball(NeighborhoodGrid grid, int row, int col, int interest){
        super(grid, row, col, interest);
    }

    /**
     * Gets current sports preference for current household
     * @return BASKETBALL
     */
    @Override
    public Sports getPreference() {
        return Sports.BASKETBALL;
    }

    /**
     * based on rules specified in the project description, the return type will change based on the influence of other household sports neighboring the current household in the next month
     * @param newGrid the updated neighborhood grid for the upcoming simulation step
     * @param month   the current month of the simulation, potentially influencing the household's state
     * @return new sport objects
     */
    @Override
    public Household next(NeighborhoodGrid newGrid, int month) {
        int baseballCount = 0;
        int soccerCount = 0;
        int footballCount = 0;
        int basketballCount = 0;

        for(int r = row-1; r <= row+1; r++){
            for(int c = column-1; c <= column+1; c++){
                if(neighborhoodGrid.inBounds(r,c)){
                    Household neighbor = neighborhoodGrid.getCurrentHousehold(r,c);
                    if(neighbor instanceof SportsHouseholds){
                        Sports preference = ((SportsHouseholds) neighbor).getPreference();
                        switch(preference){
                            case SOCCER: soccerCount++; break;
                            case BASEBALL: baseballCount++; break;
                            case FOOTBALL: footballCount++; break;
                            case BASKETBALL: basketballCount++; break;
                            default: break;

                        }
                    }

                }

            }
        }

        if(interestLevel == MAX_INTEREST){
            return new Nothing(newGrid, row, column);
        }

        if(footballCount > 5){
            return new Football(newGrid, row, column, 2);
        }

        if(soccerCount >= 2){
            return new Soccer(newGrid, row, column, 0);
        }

        if(basketballCount < 2){
            return new Everything(newGrid, row, column);
        }

        if((basketballCount + footballCount + baseballCount) > 6){
            return new Everything(newGrid, row, column);
        }



        int newInterestlvl = Math.min(interestLevel + 1, MAX_INTEREST);
        return new Basketball(newGrid, row, column, newInterestlvl);

    }

    /**
     * returns object in grid format
     * @return B#
     */
    @Override
    public String toString(){
        return "B" + interestLevel +" ";
    }
}
