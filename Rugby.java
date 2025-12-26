package edu.iastate.cs2280.hw1;
/**
 * Implements rugby logic by enforcing the rules that were stated in the PDF, this class takes in an interest level
 * @author Aariv Patel
 */
public class Rugby extends SportsHouseholds{

    Rugby(NeighborhoodGrid grid, int row, int col, int interest){
        super(grid, row, col, interest);
    }

    /**
     * Overrides the parent class function to return rugby as the prefffered sport
     * @return RUGBY
     */
    @Override
    public Sports getPreference() {
        return Sports.RUGBY;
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
       int soccerCounter = 0;
       int baseballCounter = 0;
       int basketballCounter = 0;
       int rugbyCounter = 0;

        for(int r = row-1; r <= row+1; r++){
            for(int c = column-1; c <= column+1; c++){
                if(neighborhoodGrid.inBounds(r,c)){
                    Household neighbor = neighborhoodGrid.getCurrentHousehold(r,c);
                    if(neighbor instanceof SportsHouseholds){
                        Sports preference = ((SportsHouseholds) neighbor).getPreference();
                        switch(preference){
                            case FOOTBALL: footballCounter++; break;
                            case SOCCER: soccerCounter++; break;
                            case BASEBALL: baseballCounter++; break;
                            case BASKETBALL: basketballCounter++; break;
                            case RUGBY: rugbyCounter++; break;
                            default: break;

                        }
                    }

                }

            }
        }

        if(interestLevel == MAX_INTEREST){
            return new Nothing(newGrid, row, column);
        }
        if((footballCounter+soccerCounter) >= 8){
            return new Soccer(newGrid, row, column, 2);
        }
        if(baseballCounter > (basketballCounter*2)){
            return new Baseball(newGrid, row, column, 4);
        }
        if(rugbyCounter < 2){
            return new Football(newGrid, row, column, 0);
        }

        int intLevel = Math.min(interestLevel+1, MAX_INTEREST);
        return new Rugby(newGrid, row, column, intLevel);




    }

    /**
     * turns the current object into a string
     * @return string version of current object
     */
    @Override
    public String toString(){
        return "R" + interestLevel +" ";
    }
}

