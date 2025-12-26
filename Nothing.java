package edu.iastate.cs2280.hw1;

/**
 * Implements nothing rules for next month method conversion
 * @author Aariv Patel
 */
public class Nothing extends Household{

    /**
     * no interest level needed for nothing class, instances inherited from superclass
     * @param grid neighborhood grid
     * @param row current row position
     * @param col current column position
     */
    public Nothing(NeighborhoodGrid grid, int row, int col) {
        super(grid, row, col);
    }

    /**
     * shows current household preferance
     * @return NOTHING
     */
    @Override
    public Sports getPreference(){
        return Sports.NOTHING;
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
        int basketballCounter = 0;
        int baseballCounter = 0;
        int rugbyCounter = 0;
        int everythingCounter = 0;

        for(int r = row-1; r <= row+1; r++){
            for(int c = column-1; c <= column+1; c++){
                if(neighborhoodGrid.inBounds(r,c)){
                    Household neighbor = neighborhoodGrid.getCurrentHousehold(r,c);
                        Sports preference = neighbor.getPreference();
                        switch(preference){
                            case SOCCER: soccerCounter++; break;
                            case FOOTBALL: footballCounter++; break;
                            case BASKETBALL: basketballCounter++; break;
                            case BASEBALL: baseballCounter++; break;
                            case RUGBY: rugbyCounter++; break;
                            case EVERYTHING: everythingCounter++; break;
                            default: break;

                        }
                    }

                }

            }


        if(soccerCounter > 5){
            return new Soccer(newGrid, row, column, 5);
        }
        if(footballCounter > 4){
            return new Football(newGrid, row, column, 0);
        }
        if(basketballCounter > 3){
            return new Basketball(newGrid, row, column, 0);
        }
        if(baseballCounter > 2){
            return new Baseball(newGrid, row, column, 0);
        }
        if(rugbyCounter > 1){
            return new Rugby(newGrid, row, column, 2);
        }
        if(everythingCounter > 0){
            return new Everything(newGrid, row, column);
        }

        return new Nothing(newGrid, row, column);

    }

    /**
     * formats object into grid format
     * @return N
     */
    @Override
    public String toString(){
        return "N" +"  ";
    }

}

