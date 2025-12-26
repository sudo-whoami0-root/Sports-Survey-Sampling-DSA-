package edu.iastate.cs2280.hw1;

/**
 * Baseball rule implementation class
 * @author Aariv Patel
 */
public class Baseball extends SportsHouseholds{

    /**
     * brings instance fields from superclass into subclass
     * @param grid neighborhood grid
     * @param row current row position
     * @param col current column position
     * @param interest determined interest rate
     */
    Baseball(NeighborhoodGrid grid, int row, int col, int interest){
        super(grid, row, col, interest);
    }

    /**
     * current sports preference
     * @return BASEBALL
     */
    @Override
    public Sports getPreference() {
        return Sports.BASEBALL;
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
                            default: break;

                        }
                    }

                }

            }
        }

        if(interestLevel == MAX_INTEREST){
            return new Nothing(newGrid, row, column);
        }

        if(soccerCount > 3){
            return new Soccer(newGrid, row, column, 0);
        }

        if(baseballCount < 2){
            return new Rugby(newGrid, row, column, 0);
        }

        if((baseballCount+soccerCount) > 5){
            return new Nothing(newGrid, row, column);
        }

        if(footballCount > (baseballCount*2)){
            return new Football(newGrid, row, column, 0);
        }

        int newInterestlvl = Math.min(interestLevel + 1, MAX_INTEREST);
        return new Baseball(newGrid, row, column, newInterestlvl);

    }

    /**
     * formats object into grid format
     * @return A#
     */

    @Override
    public String toString(){
        return "A" + interestLevel +" ";
    }
}
