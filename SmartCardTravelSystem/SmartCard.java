/**
 * Initialises the values for the SmartCard objects. Also initialises the journeys[] array for each SmartCard and
 * allows details to be transferred into each of those journey objects.
 *
 * @author Alex Henley
 * @version 07/06/2024
 */
public class SmartCard
{
    // instance variables
    private int cardID;                  //The ID no. of the SmartCard object.
    private char type;                   //The type of the SmartCard (C, A or S).
    private double balance;              //The balance (amount of cash) on the SmartCard.
    Journey[] journeys = new Journey[3]; //Declares an array of Journey objects, 3 slots or indexes long.
    /**
     * Constructor for objects of class SmartCard. Also sets all the objects in the journeys[] array to null.
     */
    public SmartCard()
    {
        // initialise instance variables
        cardID = 0;
        type = 0;
        balance = 0;
        for (int i = 0; i < 3; i++){
            journeys[i] = null;
        }
    }
    
    /**
     * This returns the values of the journey objects in the journeys[] array. This is useful for retrieving the
     * journey values within a relevant SmartCard object for the purpose of printing out the values of different
     * journey objects. Used in SystemInterface methods like displayCardDetails(), displayAllJournies(), 
     * transportModeOfJourney() and summaryTransportCosts().
     */public Journey[] getJourneys()
    {
        return journeys;
    }
    
    /**
     * This adds the data to each of the journey slots in array journeys[] dependant on the
     * "selection" variable (which will be incremented in the createSmartCard() method from the systemInterface() class ).
     * Selection will either equal 1, 2 or 3, with each number representing one of the three joruney slots.
     */public void addJourneyData(int selection, int journeyID, String transportMode, int startOfJourney, int endOfJourney, int distanceOfJourney)
    {
        if(journeys[selection - 1] == null) {
            journeys[selection - 1] = new Journey();
        }
        setData1(journeys[selection - 1], journeyID, transportMode, startOfJourney, endOfJourney, distanceOfJourney);
    }
    
    /**
     * This method sets the values listed in the addJourneyData() method to the selected journey object
     * (dependant on the selection variable) and creates a new object called "jrny", which will represent the
     * journey object selected. This "jrny" object is created as it can be altered regardless on what
     * journey slot is chosen.
     */private void setData1(Journey jrny, int journeyID, String transportMode, int startOfJourney, int endOfJourney, int distanceOfJourney)
    {
        jrny.setJourneyID(journeyID);
        jrny.setTransportMode(transportMode);
        jrny.setStartOfJourney(startOfJourney);
        jrny.setEndOfJourney(endOfJourney);
        jrny.setDistanceOfJourney(distanceOfJourney);
    }

    /**
     * Mutates the value to whatever is declared in the cardID variable.
     */public void setCardID(int cardID)
    {
        this.cardID = cardID;
    }
    
    /**
     * Grants access to the cardID of a specified Smartcard.
     */public int getCardID()
    {
        return cardID;
    }
    
    /**
     * Mutates the value to whatever is declared in the type variable.
     */public void setType(char type)
    {
        this.type = type;
    }
    
    /**
     * Grants access to the type of a specified Smartcard.
     */public char getType()
    {
        return type;
    }
    
    /**
     * Mutates the value to whatever is declared in the balance variable.
     */public void setBalance(double balance)
    {
        this.balance = balance;
    }
    
    /**
     * Grants access to the balance of a specified Smartcard.
     */public double getBalance()
    {
        return balance;
    }
}