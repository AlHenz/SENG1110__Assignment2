/**
 * Declares the values for each of the journey objects.
 *
 * @author Alex Henley
 * @version 07/06/2024
 */
public class Journey
{
    // instance variables
    private int journeyID;         //The ID no. of the Journey object.
    private String transportMode;  //The mode of transport for the journey (train, bus or tram).
    private int startOfJourney;    //The starting point for the journey (Between [0..10]).
    private int endOfJourney;      //The ending point for the journey (Between [0..10]).
    private int distanceOfJourney; //The total distance (amount of points travelled) for the journey.

    /**
     * Constructor for objects of class Journey
     */
    public Journey()
    {
        // initialised instance variables
        journeyID = 0;
        transportMode = "";
        startOfJourney = 0;
        endOfJourney = 0;
        distanceOfJourney = 0;
    }

    /**
     * Mutates the value to whatever is declared in the journeyID variable.
     */public void setJourneyID(int journeyID)
    {
        this.journeyID = journeyID;
    }
    
    /**
     * Grants access to the cardID of a specified Smartcard.
     */public int getJourneyID()
    {
        return journeyID;
    }
    // add comments
    /**
     * Mutates the value to whatever is declared in the transportMode variable.
     */public void setTransportMode(String transportMode)
    {
        this.transportMode = transportMode;
    }
    // add comments
    /**
     * Grants access to the transportMode of a specified Smartcard.
     */public String getTransportMode()
    {
        return transportMode;
    }
    
    /**
     * Mutates the value to whatever is declared in the startOfJourney variable.
     */public void setStartOfJourney(int startOfJourney)
    {
        this.startOfJourney = startOfJourney;
    }
    
    /**
     * Grants access to the startOfJourney of a specified Smartcard.
     */public int getStartOfJourney()
    {
        return startOfJourney;
    }
    
    /**
     *  Mutates the value to whatever is declared in the endOfJourney variable.
     */public void setEndOfJourney(int endOfJourney)
    {
        this.endOfJourney = endOfJourney;
    }
    
    /**
     * Grants access to the endOfJourney of a specified Smartcard.
     */public int getEndOfJourney()
    {
        return endOfJourney;
    }
    
    /**
     *  Mutates the value to whatever is declared in the distanceOfJourney variable.
     */public void setDistanceOfJourney(int distanceOfJourney)
    {
        this.distanceOfJourney = distanceOfJourney;
    }
    
    /**
     * Determines the value of the journies distance by retrieving the values of startOfJourney and endOfJourney.
     */public int getDistanceOfJourney()
    {
        return distanceOfJourney;
    }
}