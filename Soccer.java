package edu.iastate.cs2280.hw1;

/**
 * Soccer sport household class that is responsible for changing each month
 * @author Aariv Patel
 */
public class Soccer extends SportsHouseholds{

    /**
     * brings instanca variables from super class
     * @param grid 2d neighborhood grid
     * @param row row position
     * @param col column position
     * @param interest current interest level
     */
    Soccer(NeighborhoodGrid grid, int row, int col, int interest){
        super(grid, row, col, interest);
    }

    /**
     * current sports preference
     * @return SOCCER
     */
    @Override
    public Sports getPreference() {
        return Sports.SOCCER;
    }

    /**
     * based on rules specified in the project description, the return type will change based on the influence of other household sports neighboring the current household in the next month
     * @param newGrid the updated neighborhood grid for the upcoming simulation step
     * @param month   the current month of the simulation, potentially influencing the household's state
     * @return new sport objects
     */
    @Override
    public Household next(NeighborhoodGrid newGrid, int month) {
        int footballCounter = 0;
        int basketballCounter = 0;
        int soccerCounter = 0;
        int baseballCounter = 0;
        int rugbyCounter = 0;
        int everythingCounter = 0;

        for(int r = row-1; r <= row+1; r++){
            for(int c = column-1; c <= column+1; c++){
                if(neighborhoodGrid.inBounds(r,c)){
                    Household neighbor = neighborhoodGrid.getCurrentHousehold(r,c);

                        Sports preference =  neighbor.getPreference();
                        switch(preference){
                            case FOOTBALL: footballCounter++; break;
                            case BASKETBALL: basketballCounter++; break;
                            case SOCCER: soccerCounter++; break;
                            case RUGBY: rugbyCounter++; break;
                            case EVERYTHING: everythingCounter++; break;
                            case BASEBALL: baseballCounter++; break;
                            default: break;

                        }


                }

            }
        }

        if(interestLevel == MAX_INTEREST){
            return new Nothing(newGrid, row, column);
        }
        if((footballCounter+basketballCounter) >= soccerCounter){
            return new Everything(newGrid, row, column);
        }
        if(soccerCounter > (baseballCounter+basketballCounter+footballCounter+rugbyCounter)){
            return new Soccer(newGrid, row, column, 5);
        }
        if(rugbyCounter > 4){
            return new Rugby(newGrid, row, column, 3);
        }
        if(everythingCounter == 0){
            return new Nothing(newGrid, row, column);
        }

        int newIntLevel = Math.min(interestLevel+1, MAX_INTEREST);
        return new Soccer(newGrid, row, column, newIntLevel);



    }

    /**
     * turns current object into grid format
     * @return S#
     */
    @Override
    public String toString(){
        return "S" + interestLevel +" ";
    }
}
