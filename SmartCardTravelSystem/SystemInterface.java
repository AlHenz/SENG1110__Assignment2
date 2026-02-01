import java.io.*;
import java.util.Scanner;
/**
 * Controls the overall flow of the program, as well as all inputs and outputs.
 *
 * @author Alex Henley
 * @version 07/06/2024
 */
public class SystemInterface
{
    Scanner console = new Scanner(System.in);
    // instance variables - all set as private

    private boolean foundCard = false; //Tests to see if there are any card objects available. If so, it flips to true.
    private int option = 10;           //Used in the run() method to determine a method to call based on what option equals (which is set by user input).
    private int cardID;                //The ID no. of the SmartCard object.
    private char type;                 //The type of the SmartCard (C, A or S).
    private double balance;            //The balance (amount of cash) on the SmartCard.
    private int cardIndex;             //The index of the Smartcards[] array. Used to represent temporary variables in for loops (like 'i', which I've used multiple times).
    private int journeyNum;            //Used for the creation of a journey object. Represents the journey being edited.
    private int limitNum;              //Used for the creation of a journey object. Represents the max amount of journey objects for the SmartCard (dependant on the card type).
    private int journeyID;             //The ID no. of the Journey object.
    private String transportMode;      //The mode of transport for the journey (train, bus or tram).
    private int startOfJourney;        //The starting point for the journey (Between [0..10]).
    private int endOfJourney;          //The ending point for the journey (Between[0..10]).
    private int distanceOfJourney;     //The total distance (amount of points travelled) for the journey.
    private int selection = 1;         //Represents the slot of the journeys[] array that the data is being placed into (used also in the importing of journey data into the program).

    //These next lot are used only in method summaryTransportCosts();
    private double Fare = 0;           //A value used to represent the cost of an individual journey, with different prices depending on the transport mode of that journey.
    private double trainFare = 0;      //Represents the total cost of all journies with transport mode of "train".
    private double busFare = 0;        //Represents the total cost of all journies with transport mode of "bus".
    private double tramFare = 0;       //Represents the total cost of all journies with transport mode of "tram".
    private double trainCardFare = 0;  //Represents the total cost of all journies within a particular SmartCard object that have transport mode of "train".
    private double busCardFare = 0;    //Represents the total cost of all journies within a particular SmartCard object that have transport mode of "bus".
    private double tramCardFare = 0;   //Represents the total cost of all journies within a particular SmartCard object that have transport mode of "tram".

    String fileChecker;                //A 'switch machine' that sets the data of the String "ID" to a certain variable depending on what the last String, between "SmartCard" and "Journeys",
    //                                   was checked. For instance, if the program, when in the process of importing the file, saw the String "SmartCard" before or after seeing the String
    //                                   "Journeys", then the String "ID" and the value that accompanies "ID" (after using the split() command) will represent the SmartCard ID no. or "cardID.
    //                                   And it would be ID no. of the journey object or "journeyID" for the vice versa.

    private static SmartCard[] Smartcards = new SmartCard[10]; //Declares an array of SmartCard objects, 10 slots or indexes long.

    //methods - all set as public
    /**
     * Sets all the smartcards as empty, sets the PrintWriter that allows printing onto files 
     * and sets up the user interface.
     */public static void main (String[] args)
    {
        PrintWriter outputStream;
        SystemInterface SystemUI = new SystemInterface();
        setCardValues();
        welcomeScreen();
        SystemUI.run();
    }

    /**
     * Sets all available array slots in the array "Smartcards[]" to empty (null).
     */public static void setCardValues()
    {
        for (int i = 0; i < 10; i++){
            Smartcards[i] = null;
        }
        return;
    }
    // This was done in the main() method as it allows the program to set the slots as empty without having to be interfered with again
    // during the programs operation. I say this as I tried setting this process in the run() method, but this just ended up setting the
    // cards all back to null after a card had attempted to be created. So I figured this would be the best way of doing it.

    /**
     * Displays a nice little "Welcome" banner upon opening the program.
     */public static void welcomeScreen()
    {
        System.out.println("W    W  EEEEE  L      CCCCC   OOOOO  M     M  EEEEE");
        System.out.println("W    W  E      L     C     C O     O MM   MM  E    ");
        System.out.println("W    W  E      L     C       O     O M M M M  E    ");
        System.out.println("W WW W  EEEE   L     C       O     O M  M  M  EEEE ");
        System.out.println("WW  WW  E      L     C       O     O M     M  E    ");
        System.out.println("W    W  E      L     C     C O     O M     M  E    ");
        System.out.println("W    W  EEEEE  LLLLL  CCCCC   OOOOO  M     M  EEEEE");
        System.out.println("----------------------------------------------------------------------------");
        return;
    }//Just 'cause I wanted to

    /**
     * Displays the menu of performable actions for the user. The action they wish to perform 
     * is dependant on the nuber they type (between 1 and 9), wtih each number in the range 
     * calling a different method.
     */public void run()
    {
        foundCard = false;
        option = 10;
        //The reason why option is re-set to 10 is for an error I discovered during testing:
        // - Let's say you call a method without having any SmartCards created
        // - The method says "No Smartcard data available!" and sends you back to menu
        // - Now lets say you type a String value into the menu. It pops up with the error message
        // - Because option still equals the previous value you tried earlier, it will call that method
        //   with no Smartcards created.
        //Setting it to a value higher than the number of available options keeps it in the loop and
        //prevents it from calling a method illegaly.

        do{ //do-while supremacy - it just makes everything easier
            try{System.out.println("Please choose an option: ");
                System.out.println("(1) Create a Smartcard");
                System.out.println("(2) Erase a Smartcard");
                System.out.println("(3) Erase a travel journey");
                System.out.println("(4) Display details of a Smartcard");
                System.out.println("(5) Display all created journies");
                System.out.println("(6) Check what journies have a particular transport mode");
                System.out.println("(7) Display Summary of Transport Costs");
                System.out.println("(8) Import existing transport details");
                System.out.println("(9) Export current details onto File");
                System.out.println("(0) Exit Program");
                option = console.nextInt();
                switch (option){
                    case 1: createSmartCard();
                    case 2: deleteSmartCard();
                    case 3: deleteJourney();
                    case 4: displayCardDetails();
                    case 5: displayAllJournies();
                    case 6: transportModeOfJourney();
                    case 7: summaryTransportCosts();
                    case 8: importFile();
                    case 9: exportAsFile();
                    case 0: System.exit(0);
                }
                if (option < 0 || option > 9){
                    System.out.println("Invalid option!");
                }
            }catch (Exception e) {
                System.out.println("Non-integer inputs are not allowed!");
                console.nextLine();
            }
            //This try/catch statement will try out the instructions in the 'try' section. If the input used does not
            //correlate with the instructions, or does not allow the instructions to execute, it will 'catch' the unrelated
            //value. Because the input is nextInt() (an integer value), any value that isn't an integer will be caught and
            //stored in a nextLine() command in order to dispose of the unrelated input. 

            //This, somehow, also works with the do-while loop I have set up here, allowing the user to try again. It might be
            //that I have the 'option' variable initialised as 0, or the incorrect input will cause the while case to be true
            //everytime, not sure. But it works!
        }while(option < 0 || option > 9);
    }

    /**
     * Allows the user to set the values in the first available SmartCard object in the 
     * "Smartcards[]" array.
     */public void createSmartCard()
    {
        for (int i = 0; i < 10 && !foundCard; i++){ //For loops, also great
            if (Smartcards[i] == null){
                foundCard = true;
                cardIndex = i; //This was done as any value in 'i' would be forgotten outside the for loop, as 'i' is a variable only defined in the loop.
                break;
            }
        }
        if (!foundCard){
            System.out.println("No Smartcard slots available!");
            System.out.println("Please delete a slot before creating a new one!");
            run();
        }
        //For this method in creating SmartCards, I set an array of 10 objects. The method first checks if there are any empty smartcard slots,
        //if there are not, it will tell the user to delete before attempting to create a new one. 

        //For a newly created card, I have a temporary SmartCard object called 'newCard' in order to store the values that are being entered
        //which are then translated into the Smartcards[] array. This is much the same method used in Assignment 1 with SmartCard 'sc'.
        SmartCard newCard = new SmartCard();

        do{
            try{System.out.println("provide Smartcard ID no.: ");
                cardID = console.nextInt();
                if (cardID == 0){
                    System.out.println("Card ID no. cannot be 0!");
                }
                for (int i = 0; i < 10; i++){
                    if (Smartcards[i] != null && Smartcards[i].getCardID() == cardID){
                        System.out.println("SmartCard IDs cannot be identical!");
                        cardID = 0;
                        break;
                    }
                }
            }catch (Exception e){
                System.out.println("Non-integer inputs are not allowed!");
                console.nextLine();
            }
        }while(cardID == 0);
        newCard.setCardID(cardID);
        do{
            System.out.println("provide card type (C, A or S): ");
            type = console.next().charAt(0);
            if (Character.isLowerCase(type)){
                type = Character.toUpperCase(type);
            }
            newCard.setType(type);
            if (type != 'C' && type != 'A' && type != 'S'){
                System.out.println("Invalid type! Must be C, A or S!");
            }
        }while(type != 'C' && type != 'A' && type != 'S');
        if (type == 'C'){
            limitNum = 1;
        }else if (type == 'A'){
            limitNum = 2;
        }else {limitNum = 3;}
        //Each card type has a different number of allowable journies. The limitNum variable
        //just sets the limit that the for loop (below the next do-while loop) will abide to,
        //incrementing the journeyNum variable based on the journey object it is covering.

        do{
            try{
                System.out.println("Provide balance on card: ");
                balance = console.nextDouble();
                newCard.setBalance(balance);
                if (balance < 5){
                    System.out.println("Amount on Smartcard must be greater than $5");
                }
            }catch(Exception e){
                System.out.println("Non-integer inputs are not allowed!");
                console.nextLine();
            }
        }while(newCard.getBalance() < 5);
        Journey[] j = newCard.getJourneys();//Somehow, this doesn't break access rules, so I was honestly stoked about this :D
        //                                    This is helpful for checking if any other journies in the same SmartCard object have
        //                                    identical ID numbers (just realised that this function is pretty useless for this
        //                                    assignment as we're not editing SmartCard journey objects after creating them, only
        //                                    allowing for them to be deleted).
        for (journeyNum = 1; journeyNum <= limitNum; journeyNum++){
            do{
                try{System.out.println("Provide journey ID no.: ");
                    journeyID = console.nextInt();
                    if (journeyID == 0){
                        System.out.println("Journey ID no. cannot be 0!");//NO EMPTY ID NUMBERS!
                    }
                    for (int i = 0; i < limitNum; i++){
                        if (j[i] != null && j[i].getJourneyID() == journeyID){
                            System.out.println("Journey IDs cannot be identical!");
                            journeyID = 0;
                            break;
                        }
                    }
                }catch (Exception e){
                    System.out.println("Non-integer inputs are not allowed!");
                    console.nextLine();
                }
            }while(journeyID == 0);
            do{
                System.out.println("Provide transport mode: ");
                transportMode = console.next();
                if (!"train".equalsIgnoreCase(transportMode) && !"bus".equalsIgnoreCase(transportMode) && !"tram".equalsIgnoreCase(transportMode)){
                    System.out.println("Invalid transport mode!");
                }
                //String inputs were easy to sort out, as String variables will set any character inputted as a String. 
                //So, the only thing I needed to worry about was if the String was the correct ordered collection of characters
                //(whilst ignoring casing with the equalsIgnoreCase function).
            }while(!"train".equalsIgnoreCase(transportMode) && !"bus".equalsIgnoreCase(transportMode) && !"tram".equalsIgnoreCase(transportMode));
            do{
                try{System.out.println("Provide starting point [0..10]");
                    startOfJourney = console.nextInt();
                }catch (Exception e) {
                    console.nextLine();
                    startOfJourney = 11;
                    //I decided upon setting the values to an "out of bounds" number as it would make it easier to
                    //sort out two incorrect inputs in a single loop. Since the user can't type a number higher
                    //than 10, it would pull up the "Invalid start point. Between [0..10]" error message and
                    //allow the user to try again.
                }

                try{System.out.println("Provide ending point [0..10]");
                    endOfJourney = console.nextInt();
                }catch (Exception e) {
                    console.nextLine();
                    endOfJourney = 12;
                }

                if (startOfJourney > 10 || startOfJourney < 0){
                    System.out.println("Invalid start point. Between [0..10]");
                }
                if (endOfJourney > 10 || endOfJourney < 0){
                    System.out.println("Invalid ending point. Between [0..10]");
                }
                if (endOfJourney == startOfJourney){
                    System.out.println("Starting point cannot be equal to ending point!");
                }
            }while(endOfJourney > 10 || endOfJourney < 0 || startOfJourney > 10 || startOfJourney < 0 || endOfJourney == startOfJourney);
            if(endOfJourney > startOfJourney)
            {
                distanceOfJourney = endOfJourney - startOfJourney;
            }else {distanceOfJourney = startOfJourney - endOfJourney;}//The distance of the journey is just the number of points travelled
            //                                                          This code makes it so it doesn't matter if the start or end point is a
            //                                                          higher value than the other.
            newCard.addJourneyData(selection, journeyID, transportMode, startOfJourney, endOfJourney, distanceOfJourney);
            //Then the journey values are set to the journey object selected (based on what value selection is at)
            //Same method used for the first assignment.
            selection++;// Then selection is incremented for the next journey object
        }
        Smartcards[cardIndex] = newCard;
        selection = 1;
        run();
    }

    /**
     * Removes a created SmartCard object in the Smartcards[] array. The SmartCard object to 
     * be deleted is determined by the ID number entered by the user that matches the ID no.  
     * of the SmartCard they wish to delete.
     */public void deleteSmartCard()
    {
        for (int i = 0; i < 10 && !foundCard; i++){
            if (Smartcards[i] != null){
                foundCard = true;
                break;
            }
        }
        if (!foundCard){
            System.out.println("No Smartcard data available!");// Can't delete a card that's not there
            run();
        }
        foundCard = false;// Re-set the boolean variable foundCard back to 'false' after exiting the for loop, as we will re-use it for the
        //                   next loop. If it were to be not re-set than foundCard would be kept as true for the next loop, potentially 
        //                   deleting a card that we don't intend to delete (which, in this case, will always be the card in index 0).

        try{System.out.println("Provide Id of Smartcard you wish to delete: ");
            cardID = console.nextInt();
            for (int i = 0; i < 10 && !foundCard; i++){
                if (Smartcards[i] != null && Smartcards[i].getCardID() == cardID){
                    foundCard = true;
                    cardIndex = i;
                    break;
                }
            }
            if (foundCard){
                System.out.println("Smartcard "+cardID+" successfully deleted!");
                Smartcards[cardIndex] = null;
                run();
            }else{
                System.out.println("Smartcard with that ID not found!");
                run();
            }
        }catch(Exception e){
            System.out.println("Non-integer inputs are not allowed!");
            console.nextLine();
            run();
        }
    }

    /**
     * Removes a created Journey object within a selected SmartCard object. Same with method 
     * deleteSmartCard(), the user chooses the SmartCard by entering the cards ID no., then 
     * repeat that process for the journey within the SmartCard the user wishes to erase.
     */public void deleteJourney()
    {
        for (int i = 0; i < 10 && !foundCard; i++){
            if (Smartcards[i] != null){
                foundCard = true;
                break;
            }
        }
        if (!foundCard){
            System.out.println("No Smartcard data available!");
            run();
        }
        foundCard = false;
 
        try{System.out.println("Provide Id of Smartcard with desired journey: ");
            cardID = console.nextInt();
            for (int i = 0; i < 10 && !foundCard; i++){
                if (Smartcards[i] != null && Smartcards[i].getCardID() == cardID){
                    foundCard = true;
                    cardIndex = i;
                    break;
                }
            } 
            if (!foundCard){
                System.out.println("No Smartcard with that ID no. found!");
                run();
            }
        }catch(Exception e){
            System.out.println("Non-integer inputs are not allowed!");
            console.nextLine();
            run();
            //Decided to be more generous with the run(); calls for this purpose:
            //Mabye the user accidentally selected to delete a journey when they really
            //mean to.
        }

        Journey[] j = Smartcards[cardIndex].getJourneys();
        try{System.out.println("Provide ID no. for journey you wish to erase: ");
            journeyID = console.nextInt();
            for (int i = 0; i < limitNum; i++){
                if (j[i] != null && j[i].getJourneyID() == journeyID){
                    System.out.println("Journey "+journeyID+" successfully erased!");
                    j[i] = null;
                    run();
                }
            }
            System.out.println("No Journeys found with that ID no.!");
            run();
        }catch(Exception e){
            System.out.println("Non-integer inputs are not allowed!");
            console.nextLine();
            run();
        }
    }

    /**
     * Displays the details of a selected SmartCard (the card ID, the type of card, the 
     * balance on the card) and the details of each journey object available in the SmartCard.
     */public void displayCardDetails()
    {
        for (int i = 0; i < 10 && !foundCard; i++){
            if (Smartcards[i] != null){
                foundCard = true;
                break;
            }
        }
        if (!foundCard){
            System.out.println("No Smartcard data available!");
            run();
        }
        foundCard = false;

        do{
            try{System.out.println("Provide Id of Smartcard: ");
                cardID = console.nextInt();
                for (int i = 0; i < 10 && !foundCard; i++){
                    if (Smartcards[i] != null && Smartcards[i].getCardID() == cardID){
                        foundCard = true;
                        cardIndex = i;
                        break;
                    }
                } 
                if (!foundCard){
                    System.out.println("No Smartcard with that ID no. found!");
                }
            }catch (Exception e){
                System.out.println("Non-integer inputs are not allowed!");
                console.nextLine();
            }
        }while(!foundCard);
        System.out.println("Smartcard "+Smartcards[cardIndex].getCardID()+" has card type of "+Smartcards[cardIndex].getType()+" and total balance of $"+Smartcards[cardIndex].getBalance()+".");

        Journey[] j = Smartcards[cardIndex].getJourneys();
        for (int i = 0; i < 3; i++)
        {
            if (j[i] != null){
                System.out.println("Contains journey "+j[i].getJourneyID()+" which has transport mode of "+j[i].getTransportMode());
            }
        }
        if (j[0] == null && j[1] == null && j[2] == null){
            System.out.println("No journey data on this Smartcard");
        }
        run();
    }

    /**
     * Displays the details of all created journey objects in every SmartCard object (the 
     * ID of the journey, the mode of transport the journey, the starting point of the 
     * journey, the ending point of the journey and the total distance of the journey).
     */public void displayAllJournies()
    {
        for (int i = 0; i < 10 && !foundCard; i++){
            if (Smartcards[i] != null){
                foundCard = true;
                break;
            }
        }
        if (!foundCard){
            System.out.println("No Smartcard data available!");
            run();
        }

        for (int i = 0; i < 10; i++){
            if (Smartcards[i] != null){
                Journey[] j = Smartcards[i].getJourneys();
                for (int n = 0; n < 3; n++){
                    if (Smartcards[i] != null && j[n] != null){
                        System.out.println("Journey "+j[n].getJourneyID()+" in Smartcard "+Smartcards[i].getCardID()+
                            " has transport mode "+j[n].getTransportMode()+", starts at point "+
                            j[n].getStartOfJourney()+" and ends at point "+j[n].getEndOfJourney()+
                            " with a total distance of "+j[n].getDistanceOfJourney()+" points.");
                    }
                }
            }
        }
        run();
    }

    /**
     * The user enters in a transport mode out of the three different ones available (train, bus, tram), then the program displays every created 
     * journey object that has that transport mode.
     */public void transportModeOfJourney()
    {
        for (int i = 0; i < 10 && !foundCard; i++){
            if (Smartcards[i] != null){
                foundCard = true;
                break;
            }
        }
        if (!foundCard){
            System.out.println("No Smartcard data available!");
            run();
        }

        do{
            System.out.println("Provide transport mode: ");
            transportMode = console.next();
            if (!"train".equalsIgnoreCase(transportMode) && !"bus".equalsIgnoreCase(transportMode) && !"tram".equalsIgnoreCase(transportMode)){
                System.out.println("Invalid transport mode!");
            }
        }while(!"train".equalsIgnoreCase(transportMode) && !"bus".equalsIgnoreCase(transportMode) && !"tram".equalsIgnoreCase(transportMode));

        for (int i = 0; i < 10; i++){
            if (Smartcards[i] != null){
                Journey[] j = Smartcards[i].getJourneys();
                for (int n = 0; n < 3; n++){
                    if (j[n] != null && transportMode.equalsIgnoreCase(j[n].getTransportMode())){
                        System.out.println("Journey "+j[n].getJourneyID()+" has this transport mode, and belongs to Smartcard "+
                            Smartcards[i].getCardID());
                    }
                }
            }
        }
        run();
    }

    /**
     * This method displays the summary costs for all journeys under each transport mode. For instance, if there are 3 journies with transport 
     * mode train, then the program will get the fare cost for a train journey 3 times and add them to the "trainFare" variable. The program 
     * will then print the total for train fares for the user to see.
     */public void summaryTransportCosts()
    {
        for (int i = 0; i < 10 && !foundCard; i++){
            if (Smartcards[i] != null){
                foundCard = true;
                break;
            }
        }
        if (!foundCard){
            System.out.println("No Smartcard data available!");
            run();
        }

        for (int i = 0; i < 10; i++){
            if (Smartcards[i] != null){
                Journey[] j = Smartcards[i].getJourneys();
                for (int n = 0; n < 3; n++){
                    if (j[n] != null){
                        if (Smartcards[i].getType() == 'C'){
                            Fare = 1.50 + 1.86 * j[n].getDistanceOfJourney();
                        }else if (Smartcards[i].getType() == 'A'){
                            Fare = 1.50 + 2.24 * j[n].getDistanceOfJourney();
                        }else if (Smartcards[i].getType() == 'S'){
                            Fare = 1.50 + 1.60 * j[n].getDistanceOfJourney();
                        }
                        if ("train".equalsIgnoreCase(j[n].getTransportMode())){
                            trainFare += Fare;
                            trainCardFare += Fare;
                        }else if ("bus".equalsIgnoreCase(j[n].getTransportMode())){
                            busFare += Fare;
                            busCardFare += Fare;
                        }else if ("tram".equalsIgnoreCase(j[n].getTransportMode())){
                            tramFare += Fare;
                            tramCardFare += Fare;
                        }
                    }
                }
                
                trainCardFare = Math.round(trainCardFare * 100.0)/100.0;
                busCardFare = Math.round(busCardFare * 100.0)/100.0;
                tramCardFare = Math.round(tramCardFare * 100.0)/100.0;
                //This Math.round() apparently works for rounding to 2 dec. places.
                //Tried it on a handful of examples and they all worked.
                
                System.out.println("SmartCard "+Smartcards[i].getCardID()+": ");
                if (trainCardFare > 0){
                    System.out.println("Total cost of train journies is: $"+trainCardFare);
                }
                if (busCardFare > 0){
                    System.out.println("Total cost of bus journies is: $"+busCardFare);
                }
                if (tramCardFare > 0){
                    System.out.println("Total cost of tram journies is: $"+tramCardFare);
                }  
                System.out.println();
                trainCardFare = 0;
                busCardFare = 0;
                tramCardFare = 0;
            }
        }
        
        trainFare = Math.round(trainFare * 100.0)/100.0;
        busFare = Math.round(busFare * 100.0)/100.0;
        tramFare = Math.round(tramFare * 100.0)/100.0;
        
        if (trainFare > 0){
            System.out.println("Total cost of all combined train journies is: $"+trainFare);
        }else{
            System.out.println("No train fares.");
        }
        if (busFare > 0){
            System.out.println("Total cost of all combined bus journies is: $"+busFare);
        }else{
            System.out.println("No bus fares.");
        }
        if (tramFare > 0){
            System.out.println("Total cost of all combined tram journies is: $"+tramFare);
        }else{
            System.out.println("No tram fares.");
        }
        System.out.println();
        run();
    }

    /**
     * Prints out the details on an external text (.txt) file into the program. Note: the text file must fit a certain format 
     * in order to properly import the details displayed on the file - a format which the exportAsFile() method fufills.
     */public void importFile() throws IOException
    {
        for (int i = 0; i < 10 && !foundCard; i++){
            if (Smartcards[i] != null){
                foundCard = true;
                System.out.println("File can only be imported if all card slots are empty!");
                run();
            }
        }
        
        boolean addToCard = false;//This boolean is used to determine if the data being read off of
        //                          the file is being added to the SmartCard slots or the Journey 
        //                          slots.
        cardIndex = -1;//cardIndex is set is set to -1 as it is incremented each time the String
        //               "SmartCard" is read.
        boolean isEmpty = false;//This boolean checks if the line its reviewing is empty or not.
        // I did this becasue of the potential for more than one empty space to be lined up together
        // This prevents the program from adding journey details to a card that may have a type that
        // onlt accepts one journey, for instance.
        // (Found this error out from the TravelStats.txt example given with the assignment, as
        //  the file has two empty spaces after the last line of readable text).
        System.out.println("Enter file name: ");
        String fileName = console.next();
        Scanner inputStream;

        try
        {
            System.out.println("The file "+fileName+" has the following information: ");
            System.out.println();
            inputStream = new Scanner(new File(fileName));
            SmartCard newCard = new SmartCard();
            while (inputStream.hasNextLine()){
                String str = inputStream.nextLine();
                System.out.println(str);
                String[] arrOfStr = str.split(" ");
                //This splits the line of the string apart into different objects depending on how
                //many empty spaces between words there are ("Hello World" would be split into an
                //array with 2 elements, element 1 [0] would be "Hello" and element 2 [1] would be
                //"World)

                //In this case, the 2nd element of the string (index 1) will be the value that will
                //be assigned to the different variables we use in the SmartCard objects and the
                //journey objects.
                switch (arrOfStr[0]){
                    case "SmartCard":
                        {
                            newCard = new SmartCard();
                            cardIndex++;
                            addToCard = true;
                            isEmpty = false;
                            fileChecker = "SmartCard";
                            selection = 0;//Selection is initially set to 0 for journies:
                            //              This is becasue of the TravelStats.txt format. There is
                            //              an additional space after "Journeys", and selection is
                            //              incremented for each empty space. This just prevents
                            //              the program from adding data to a journey slot that
                            //              doesn't exist.
                            break;
                        }
                    case "ID":
                        {
                            if ("SmartCard".equals(fileChecker)){
                                cardID = Integer.parseInt(arrOfStr[1]);
                                //For this example, If the first element
                            }else if ("Journeys".equals(fileChecker)){
                                isEmpty = false;//Sets the isEmpty back to false at the start of
                                //                each journeyID for each new journey object for
                                //                a relevant card.
                                journeyID = Integer.parseInt(arrOfStr[1]);
                            }
                            break;
                        }
                    case "Type":
                        {
                            type = arrOfStr[1].charAt(0);
                            break;
                        }
                    case "Balance":
                        {
                            balance = Double.parseDouble(arrOfStr[1]);
                            break;
                        }
                    case "Journeys":
                        {
                            Journey[] j = newCard.getJourneys();
                            addToCard = false;
                            isEmpty = false;
                            fileChecker = "Journeys";
                            break;
                        }
                    case "Mode":
                        {
                            transportMode = arrOfStr[1];
                            break;
                        }
                    case "Start":
                        {
                            startOfJourney = Integer.parseInt(arrOfStr[1]);
                            break;
                        }
                    case "End":
                        {
                            endOfJourney = Integer.parseInt(arrOfStr[1]);
                            break;
                        }
                    case "Distance":
                        {
                            distanceOfJourney = Integer.parseInt(arrOfStr[1]);
                            break;
                        }
                    case "":
                        {
                            if (addToCard){
                                if (!isEmpty){
                                    newCard.setCardID(cardID);
                                    newCard.setType(type);
                                    newCard.setBalance(balance);
                                    Smartcards[cardIndex] = newCard;
                                }
                            }else{
                                if (!isEmpty){
                                    if (selection > 0){//This is just a precautionary measure, since slection starts at 0.
                                        newCard.addJourneyData(selection, journeyID, transportMode, startOfJourney, endOfJourney, distanceOfJourney);
                                    }
                                    selection++;
                                }
                            }

                            isEmpty = true;//After the empty space is pasted, the isEmpty is set to true
                            //Stops the program from being able to execute the code above if there is another empty space right after the one just inspected.
                            break;
                        }
                }
            }
            inputStream.close();
        }catch (Exception e){
            System.out.println("Error opening file "+fileName+"!");
            run();
        }
        run();
    }

    /**
     * Exports the current details on each SmartCard that have filled out, and prints them out onto a text (.txt) file.
     */public void exportAsFile() throws IOException
    {
        for (int i = 0; i < 10 && !foundCard; i++){
            if (Smartcards[i] != null){
                foundCard = true;
                break;
            }
        }
        if (!foundCard){
            System.out.println("Please fill in at least one Smartcard before exporting!");
            run();
        }

        System.out.println("Provide name for file: ");
        String fileName = console.next();

        PrintWriter outFile = new PrintWriter(fileName);
        for (int i = 0; i < 10; i++){
            if (Smartcards[i] != null){
                outFile.println("SmartCard");
                outFile.println("ID "+Smartcards[i].getCardID());
                outFile.println("Type "+Smartcards[i].getType());
                outFile.println("Balance "+Smartcards[i].getBalance());
                outFile.println();
                outFile.println("Journeys");
                outFile.println();
                Journey[] j = Smartcards[i].getJourneys();
                for (int n = 0; n < 3; n++){
                    if (j[n] != null){
                        outFile.println("ID "+j[n].getJourneyID());
                        outFile.println("Mode "+j[n].getTransportMode());
                        outFile.println("Start "+j[n].getStartOfJourney());
                        outFile.println("End "+j[n].getEndOfJourney());
                        outFile.println("Distance "+j[n].getDistanceOfJourney());
                        outFile.println();
                    }
                }
            }
        }
        //This format for printing the text on the file (above) was done to fit the format of the TravelStats.txt file
        //given as an example with the assignment.
        System.out.println("Imformation exported to file "+fileName);
        outFile.close();
        run();
    }
}