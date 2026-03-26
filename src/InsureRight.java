import java.util.ArrayList;

public class InsureRight {
    // Planning InsureRight's Methods and Inter-Method Relationships:
    // (2) AddPolicy ∪ (3) RemovePolicy ⊆ (1) RegisterClient
    // (4) PrintClientDetails ⊆ (5) PrintAllClientDetails
    // (0) MainMenu ⊆ (1), (2), (3), (4), (5)

    // CLASS VARIABLES
    private ArrayList<Client> clients = new ArrayList<Client>();
    private ArrayList<Policy> policies = new ArrayList<Policy>();

    // NON-MENU METHODS
    // :Getter() Methods
    public ArrayList<Client> getClients() { return this.clients;}
    public ArrayList<Policy> getPolicies() { return this.policies;}
    public Policy getPolicy(String policyID){
        // fetch policy by policyID
        for (Policy policy : this.getPolicies()) {
            if (policy != null && policy.getPolicyId().equals(policyID)) {
                return policy;
            }
        }
        return null;
    }
    public Client getClient(String clientID) {
        // fetch client by clientID
        for (Client client: clients) {
            if (client != null && client.getClientId().equals(clientID)) {
                return client;
            }
        }
        return null;
    }

    // :Setter() Methods
    public void addClient(Client client) {
        clients.add(client);
    }
    public void removeClient(Client client) {
        clients.remove(client);
    }
    public void appendPolicy(Policy policy) {
        // :Setter() function to append brand-new policies to system
        policies.add(policy);
    }

    // DATA HANDLING METHODS
    // Client and Policy Object Sub-Methods
    public void setClientPolicy(Client client, int index, String policyID) {
        try {
            Policy policy = this.getPolicy(policyID);
            client.addPolicy(policy, index);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception: slot " + (index+1) + " is out of range.");
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage() + "\nReturning to main menu.");
        }
    }

    public boolean policyExists(String policyID) {
        for (Policy policy: this.getPolicies()) {
            if (policy != null && policy.getPolicyId().equals(policyID)) {
                return true;
            }
        }
        return false;
    }

    // MENU METHODS
    // (5) Print All Client Details
    public void printAllClientDetails() {
        int clientsProcessed = 0;
        try {
            // (a) attempt to print out all clients
            System.out.println("\n(CURRENTLY VIEWING ALL CLIENT INFORMATION)");

            for (Client client : this.getClients()) {
                client.printSummary();
                System.out.println("----------------------------------------------------------------------------");
                clientsProcessed += 1;
            }
        }
        catch (Exception e) {
            // (b) catch any errors during the process
            System.out.println("Error! An error occured when trying to print client details: " + e.getMessage());
        }
        finally {
            // (c) always output how many clients were processed until the error
            // no matter whether code errors or not
            System.out.println("[" + clientsProcessed + " client(s) were processed]");
            IO.readln("\nEnter Any Input to Return to Main Menu\n>> ");
        }
    }

    // (4) Print Client Details
    public void printClientDetails() {
        // (a) validate clientID is of a correct format
        String clientID = IO.readln("Please enter a Client ID:\n>> ");
        if (!clientID.matches("^CL-(\\d{4})$")) {
            System.out.println("Error! You entered an invalid ID that wasn't of the format PL-XXXX," +
                    "where X is a digit!\n");
            return;
        }

        // (b) fetch client from the system
        Client client = this.getClient(clientID);

        if (client == null) {
            System.out.println("Error! Client not found!");
            return;
        }

        // (c) print out the client's summary
        System.out.println("\n(CURRENTLY VIEWING CLIENT INFORMATION)");

        client.printSummary();

        IO.readln("\nEnter Any Input to Return to Main Menu\n>> ");
        System.out.print("\n");
    }

    // (3) AddPolicy
    public void addPolicy(Client client) {
        // add a policy via an ID, given that ID is of a valid format
        String policyID = IO.readln("Please enter a PolicyID! (with format PL-XXXX)\n>> ");
        if (!policyID.matches("^PL-(\\d{4})$")) {
            System.out.println("Error! You entered an invalid ID that wasn't of the format PL-XXXX," +
                    "where X is a digit!\n");
            return;
        }

        // (a) prepare "pos" to store the slot # where the end-user is trying to
        // save the new policy, in the client object's .policies store
        int pos = -1;

        try {
            // (b) print out header info about client
            System.out.println("\nDisplay Client's Current Policies");
            System.out.println("\nClientID: " + client.getClientId() + " " + client.getClientName());

            // (c) go through and systematically print out the status of each
            // slot # in the client's .policies datastore
            int index = 0;
            for (Policy policy: client.getPolicies()) {
                index++;
                if (policy == null) {
                    // indicate slot (i) is empty, ready for the system
                    // to write into, without overwriting anything
                    System.out.println("> [" + index + "] " + "(None)");
                }
                else {
                    // indicate slot (i) is occupied
                    // then display info about what policy is occupying it
                    System.out.println("> [" + index + "] " + "PolicyID: " + policy.getPolicyId()
                            + " (" + policy.getClass().getSimpleName() + ")");
                }
            }
            // (d) now finally try to read the user's input, as to what
            // slot # they wish to put the new or existing policy object in
            pos = Integer.parseInt(IO.readln("""
                    \nPlease specify the # slot (1-5) that \
                    you wish to add your new Policy into!
                    >>\s""")) - 1;
        } catch (NumberFormatException e) {
            // catch any exceptions for "pos" variable
            System.out.println("Exception: java.lang.NumberFormatException - please enter a whole number.");
            return;
        } catch (Exception e) {
            // catch any exceptions for "pos" variable (again)
            System.out.println("Exception: java.util.InputMismatchException - unexpected input.");
            return;
        }

        // (e) if the policy the end-user is trying to link to the client doesn't
        // exist yet, then create it
        if (!policyExists(policyID)) {
            Policy policy = this.createPolicy(policyID);
            if (policy == null) return;

            this.appendPolicy(policy);
        }

        // (f) finally, link the policy object to the client
        setClientPolicy(client, pos, policyID);
    }

    public Policy createPolicy(String policyID){
        // (a) begin a sub-menu loop, to restart the sub-menu in case
        // of any invalid inputs
        while (true) {
            // (b) inform end-user of their menu options
            String policyType = IO.readln("""
                    \nPlease enter a Policy type: \s
                    > Health\s
                    > Motor\s
                    > Home \s
                    > Exit (Quit)\s
                    
                    >>\s""").toLowerCase();

            // (c) allow for early exit in case user makes an invalid input or chooses
            // to leave the menu
            if (policyType.equals("exit")) return null;
            if (!policyType.matches("health|motor|home|exit")) {
                System.out.println("\nError! You didn't input a valid policy type!");
                continue;
            }

            // (d) collect the general information shared across each policy class
            // to begin with
            String providerName = IO.readln("\nPlease enter a providerName:\n>> ");

            double coverageAmount;
            try {
                coverageAmount = Double.parseDouble(IO.readln("Please enter a coverageAmount:\n>> £"));
            } catch (NumberFormatException e) {
                System.out.println("Exception: java.lang.NumberFormatException - please enter a whole number.");
                return null;
            } catch (Exception e) {
                System.out.println("Exception: java.util.InputMismatchException - unexpected input.");
                return null;
            }

            // (e) then collect the specialised information that is necessary for
            // the class that the end-user picked
            Policy policy = null;
            switch (policyType) {
                case "health": {
                    // create a healthPolicy, whilst avoiding errors
                    int age;
                    try {
                        age = Integer.parseInt(IO.readln("Please enter an Age:\n>> "));
                    } catch (NumberFormatException e) {
                        System.out.println("Exception: java.lang.NumberFormatException - please enter a whole number.");
                        break;
                    } catch (Exception e) {
                        System.out.println("Exception: java.util.InputMismatchException - unexpected input.");
                        break;
                    }

                    boolean preExisting = Boolean.parseBoolean(IO.readln("Please specify whether preExisting:\n>> "));
                    policy = new HealthPolicy(policyID, providerName, coverageAmount, age, preExisting);
                    break;
                }
                case "motor": {
                    // create a motorPolicy, whilst avoiding errors
                    double vehicleValue;
                    try {
                        vehicleValue = Double.parseDouble(IO.readln("Please enter an vehicle value:\n>> £"));
                    } catch (NumberFormatException e) {
                        System.out.println("Exception: java.lang.NumberFormatException - please enter a whole number.");
                        break;
                    } catch (Exception e) {
                        System.out.println("Exception: java.util.InputMismatchException - unexpected input.");
                        break;
                    }

                    int yearsNoClaims;
                    try {
                        yearsNoClaims = Integer.parseInt(IO.readln("Please specify how many years without any claims:\n>> "));
                    } catch (NumberFormatException e) {
                        System.out.println("Exception: java.lang.NumberFormatException - please enter a whole number.");
                        break;
                    } catch (Exception e) {
                        System.out.println("Exception: java.util.InputMismatchException - unexpected input.");
                        break;
                    }

                    policy = new MotorPolicy(policyID, providerName, coverageAmount, vehicleValue, yearsNoClaims);
                    break;
                }
                case "home": {
                    // create a homePolicy whilst avoiding errors
                    double propertySqm;
                    try {
                        propertySqm = Double.parseDouble(IO.readln("Please enter property m^2 size:\n>> "));
                    } catch (NumberFormatException e) {
                        System.out.println("Exception: java.lang.NumberFormatException - please enter a whole number.");
                        break;
                    } catch (Exception e) {
                        System.out.println("Exception: java.util.InputMismatchException - unexpected input.");
                        break;
                    }

                    boolean floodRisk = Boolean.parseBoolean(IO.readln("Please specify whether there is a flood risk (true/false):\n>> "));
                    policy = new HomePolicy(policyID, providerName, coverageAmount, propertySqm, floodRisk);
                    break;
                }
                default:
                    System.out.println("\nError! You didn't input a valid policy type!");
                    continue;
            }

            return policy;
        }
    }

    // (2) RemovePolicy
    public void removePolicy(Client qClient, String policyID){
        // (a) check to see whether the end-user wants to remove the policy
        // from every other client, in addition to the one they've queried
        int removeFromAll = -1;
        while (removeFromAll == -1) {
            try {
                removeFromAll = Integer.parseInt(IO.readln("""
                    Do you want to remove this policy from \
                    all the other clients that have it? (Sub-menu)\s
                    (0 - No)\s
                    (1 - Yes)\s
                    >>\s"""));
                if (removeFromAll != 1 && removeFromAll != 0) {
                    System.out.println("Please select either 1 or 0!!\n");
                    removeFromAll = -1;
                }
            } catch (NumberFormatException e) {
                System.out.println("Exception: java.lang.NumberFormatException - please enter a whole number.");
                return;
            } catch (Exception e) {
                System.out.println("Exception: java.util.InputMismatchException - unexpected input.");
                return;
            }
        }

        // (b) remove the policy from either every client that has it
        // or only the client specified by the method's argument, depending
        // on the earlier option picked
        for (Client client: this.clients) {
            if (client == null) {
                continue;
            }
            if (removeFromAll != 1 && client != qClient) {
                continue;
            }
            int removeIndex = -1;
            Policy[] policies = client.getPolicies();
            for (int i = 0; i < 5; i++) {
                Policy policy = policies[i];
                if (policy != null && policy.getPolicyId().equals(policyID)) {
                    removeIndex = i;
                }
            }
            client.removePolicy(removeIndex);
        }

        // (c) finally, make sure to clean policy from the (mock) database's memory
        // if no client is actually linked to it anymore, in order to avoid potential
        // memory leaks...
        int policyCount = 0;
        for (Client client: this.clients) {
            Policy[] policies = client.getPolicies();
            for (Policy policy: policies) {
                if (policy != null && policy.getPolicyId().equals(policyID)) {
                    policyCount += 1;
                }
            }
        }
        if (policyCount == 0) {
            Policy policy = this.getPolicy(policyID);
            policies.remove(policy);
        }
    }
    public void removePolicy() {
        // **OVERLOADED version of removePolicy(<client>, <policyID>)...
        // so that the main menu loop can call the operation as a one-liner function
        // simplifying the syntax of the main menu loop

        // (a) fetch client safely
        Client client = this.queryClient();

        // (b) given that the client exists, begin preparing to remove a policy
        // that the client is linked to
        if (client != null) {
            String policyID = IO.readln("Please specify the PolicyID that " +
                    "you wish to remove from the Client!\n>> ");
            if (!policyID.matches("^PL-(\\d{4})$")) {
                System.out.println("Error! You entered an invalid ID that wasn't of the format PL-XXXX," +
                        "where X is a digit!\n");
                return;
            }

            // transfer over to the original version of the method...
            removePolicy(client, policyID);
        }
        else {
            System.out.println("Error! Client not found!");
            return;
        }
    }

    public void manageClientPolicies(Client client) {
        // (a) open up a new sub-menu for the end-user to manage client policies
        System.out.println("\nYou can now manage the policies of your client!");

        // (b) open up command loop to handle policy operations...
        int command = -1;
        while (true) {
            // need to error handle here
            try {
                // (c) accept command inputs that are valid
                System.out.println("\nClient Policy Manager (Sub-Menu)\n");
                System.out.println("""
                        (0) - Exit\
                        
                        (1) - Add Policy\
                        
                        (2) - Remove Policy
                        """);
                command = Integer.parseInt(IO.readln("Please enter an input!\n>> "));
            }
            catch(NumberFormatException e) {
                System.out.println("Invalid command entered!\n" +
                        "You must enter a number!)");
                continue;
            }

            // (d) exit program if end-user specifies so
            if (command == 0) break;

            // (e) use any other operation, given the user hasn't exited
            switch (command) {
                case 1: {
                    // add a new policy to the client
                    this.addPolicy(client);
                    break;
                }
                case 2: {
                    // remove the policy from the client, given that the
                    // specified policyID for it is valid
                    String policyID = IO.readln("Please specify the PolicyID that " +
                            "you wish to remove from the Client! (with format PL-XXXX)\n>> ");
                    if (!policyID.matches("^PL-(\\d{4})$")) {
                        System.out.println("Error! You entered an invalid ID that wasn't of the format PL-XXXX," +
                                "where X is a digit!\n");
                        continue;
                    }

                    this.removePolicy(client, policyID);
                    break;
                }
                default: {
                    System.out.println("Invalid command entered!\n" +
                            "You must enter either 0, 1, or 2!)");
                }
            }
        }
    }

    // (1) RegisterClient
    public void registerClient() {
        // (a) Explain to the user which sub-menu they are accessing
        System.out.println("\nYou have selected to register a new client:\n");

        // (b) Allow user to enter some basic information to register a new client
        Client client = new Client();
        String clientName = IO.readln("Please enter the name of your client\n>> ");
        double clientIncome = -1;
        try {
            clientIncome = Double.parseDouble(IO.readln("Please enter the monthlyIncome of your client\n>> £"));
        } catch (NumberFormatException e) {
            System.out.println("Exception: java.lang.NumberFormatException - please enter a whole number.");
            return;
        } catch (Exception e) {
            System.out.println("Exception: java.util.InputMismatchException - unexpected input.");
            return;
        }

        // (c) validate whether the new clientID the client object is to have
        // is in the correct format or not
        String clientID = IO.readln("Please enter an ID for your client (with format: CL-XXXX)\n>> "); // replace with an ID Generator
        if (!clientID.matches("^CL-(\\d{4})$")) {
            System.out.println("Error! You entered an invalid ID that wasn't of the format CL-XXXX," +
                    "where X is a digit!\n");
            return;
        }

        // (d) instantiate the client object manually
        client.setClientName(clientName);
        client.setMonthlyIncome(clientIncome);
        client.setClientId(clientID);

        // (e) add the client to the system
        this.addClient(client);

        // (f) send end-user to a menu, where they can now
        // immediately declare existing policies for the client if needed
        manageClientPolicies(client);
    }

    // CLIENT OPERATION METHODS
    public Client queryClient() {
        // safely fetch a client (this method is here to follow D.R.Y)
        String clientID = IO.readln("Please enter an ID to fetch your client (with format: CL-XXXX)\n>> "); // replace with an ID Generator
        if (!clientID.matches("^CL-(\\d{4})$")) {
            System.out.println("Error! You entered an invalid ID that wasn't of the format CL-XXXX," +
                    "where X is a digit!\n");
            return null;
        }

        return this.getClient(clientID);
    }

    public void modifyClient(String operation) {
        // (a) fetch client object from the system first
        Client client = this.queryClient();
        if (client == null) {
            System.out.println("Error! That specified client doesn't exist!\n");
            return;
        }

        // (b) choose a client-related operation, depending on the
        // enum specified by the argument "operation"
        switch (operation) {
            case "AddPolicy": {
                this.addPolicy(client);
                break;
            }
            default:
                // pass
                break;
        }
    }

    // (0) MainMenu
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        InsureRight program = new InsureRight();

        // display banner when program initialises
        IO.println(String.format(
                "------------------------------------------------------\n"
                + "|         I  N  S  U  R  E  •  R  I  G  H  T         |\n"
                + "------------------------------------------------------"));

        // open up a CLI menu in a main program loop
        int code = -1;

        while (code != 6) {
            System.out.println("Welcome to the Main Menu!\n\nYou have the following options:");
            System.out.println("> [1] Register a new client\n" +
                    "> [2] Add a policy to a client\n" +
                    "> [3] Remove a policy from a client\n" +
                    "> [4] Print a client’s details\n" +
                    "> [5] Print all clients and their policies\n" +
                    "> [6] Exit\n");

            // validate that input # is actually a number
            try {
                code = Integer.parseInt(IO.readln("Please choose an option (by entering a number from 1 to 6)\n>> "));
            } catch (NumberFormatException e) {
                System.out.println("Exception: java.lang.NumberFormatException - please enter a whole number.");
                continue;
            } catch (Exception e) {
                System.out.println("Exception: java.util.InputMismatchException - unexpected input.");
                continue;
            }

            // navigate to different screens depending on option
            switch (code) {
                case 1: {
                    program.registerClient();
                    break;
                }
                case 2: {
                    // .modifyClient(<enum.clientMethod>) is a generalised method
                    // that could be expanded upon in the future, and is mainly
                    // here for the sake of D.R.Y and simplifying the main loop's code
                    program.modifyClient("AddPolicy");
                    break;
                }
                case 3: {
                    program.removePolicy();
                    break;
                }
                case 4: {
                    program.printClientDetails();
                    break;
                }
                case 5: {
                    program.printAllClientDetails();
                    break;
                }
                case 6: {
                    // the code will break and exit the program
                    // once the loop tries to run again after this point
                    break;
                }
                default: {
                    break;
                }
            }
        }

    }
}