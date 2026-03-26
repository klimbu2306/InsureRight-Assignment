import java.util.regex.Pattern;

public class Client implements Assessable {
    // CLASS ATTRIBUTES
    private String clientId;
    private String clientName;
    private double monthlyIncome;
    private Policy[] policies;

    // CLASS CONSTRUCTOR
    public Client(){
        // default constructor
        this("CL-0000", "Anonymous Foo", 50_000);
    }
    public Client(String clientId, String clientName, double monthlyIncome,
                  Policy[] policies) {
        // parameterized constructor, with existing policies being declared
        this.setClientId(clientId);
        this.setClientName(clientName);
        this.setMonthlyIncome(monthlyIncome);
        this.setPolicies(policies);
    }
    public Client(String clientId, String clientName, double monthlyIncome) {
        // parameterized constructor, with a blank .policies attribute
        this.setClientId(clientId);
        this.setClientName(clientName);
        this.setMonthlyIncome(monthlyIncome);
        this.setPolicies(new Policy[5]);
    }

    // INTERFACE METHODS
    public boolean isWithinCoverageLimit(){
        // calculate whether the client is within their coverage limit 
        // based on their monthly income and total monthly premium
        double totalCoverage = 0.0;
        for (Policy policy: this.getPolicies()) {
            if (policy != null) {
                totalCoverage += policy.monthlyPremium();
            }
        }
        return totalCoverage <= (this.getMonthlyIncome() * 0.4);
    }
    public void printSummary(){
        // (a) prepare a section of the summary output with "policyStatement"
        // and fetch the client's policies
        StringBuilder policyStatement = new StringBuilder();
        Policy[] policies = this.getPolicies();

        // (b) fetch and pre-prepare the formatting of several attributes that
        // will be displayed in the summary
        int policyCount = 0;
        double totalPremium = 0;
        String monthlyIncome = String.format("%,.2f", this.getMonthlyIncome());
        String limitPremium = String.format("%,.2f", (0.4 * this.getMonthlyIncome()));
        String withinCoverageAmount = this.isWithinCoverageLimit() ? "YES": "NO";

        // (c) begin compiling a formatted list of details about each policy the
        // client is linked to and calculate specifics of each policy that the
        // client has
        for (int i = 0; i < policies.length; i++) {
            Policy policy = policies[i];
            if (policy != null) {
                // fetch a simplified version of the policy object's class name,
                // omitting "Policy" from it
                String className = policy.getClass().getSimpleName();
                String policyType = className.replace("Policy", "");

                policyStatement.append(String.format("%-10s %-8s %-15s £%-12s £%-15s\n",
                        policy.getPolicyId(),
                        policyType,
                        policy.getProviderName(),
                        String.format("%,.2f", policy.getCoverageAmount()),
                        String.format("%,.2f", policy.monthlyPremium())
                ));
                policyCount += 1;
                totalPremium += policy.monthlyPremium();
            }
        }

        // (d) finally format the total premium that was calculated in the above
        // loop (that was simultaneously compiling policy information)
        String fTotalPremium = String.format("%,.2f", totalPremium);

        // (e) print out client summary in neat rows
        System.out.println("\nClient: " + this.getClientId() + "  " + this.getClientName()
                + "  Income: £" + monthlyIncome
                + "  Policies: " + policyCount + "/5"
                + "\nWithin coverage limit - " + withinCoverageAmount
                + "  (Total Premium: £" + fTotalPremium + "/" + "Limit: £" + limitPremium + ")\n");
        System.out.printf("%-10s %-8s %-15s %-12s %-15s\n",
                "PolicyID", "Type", "Provider", "Coverage", "MonthlyPremium");
        System.out.println(policyStatement);
    }

    // CLASS METHODS
    // :Getter() Methods
    public String getClientId(){return this.clientId;}
    public String getClientName(){return this.clientName;}
    public double getMonthlyIncome(){return this.monthlyIncome;}
    public Policy[] getPolicies(){return this.policies;}

    // :Setter() Methods
    public void setClientId(String clientId){
        // force regex rule of "CL-dddd" where d is any valid digit
        assert clientId.matches("^CL-(\\d{4})$");
        this.clientId = clientId;
    }
    public void setClientName(String clientName){
        this.clientName = clientName;
    }
    public void setMonthlyIncome(double monthlyIncome){
        assert monthlyIncome >= 0.0;
        this.monthlyIncome = monthlyIncome;
    }
    public void setPolicies(Policy[] policies){
        assert (policies != null);
        assert (policies.length <= 5);
        this.policies = policies;
    }

    public void addPolicy(Policy policy, int slot) throws Exception {
        // runtime :Setter() method for .policies...
        // (a) error if policyID is invalid
        if (!policy.getPolicyId().matches("^PL-(\\d{4})$")) {
            throw new Exception("Policy ID format is invalid: " + policy.getPolicyId());
        }
        // (b) check whether policy can even be added to the client
        // (bearing in mind, coverage rules that may cause them to go over
        // InsureRight's their coverage limits)
        double total = 0;
        for (Policy p : this.getPolicies()) {
            if (p != null) total += p.monthlyPremium();
        }

        // (c) if coverage limit will be exceeded, error immediately
        if (total + policy.monthlyPremium() > this.getMonthlyIncome() * 0.4) {
            throw new Exception("Error! total premium exceeds 40% of monthly income!!" +
                    "\n\n(WARNING MESSAGE: COULD NOT ADD POLICY" + policy.getPolicyId() + "DUE TO INSURE RIGHT'S COVERAGE LIMIT RULE"
                    + ")\n");
        }

        // (e) else, add the new policy to the client's list of linked policies
        this.policies[slot] = policy;
    }

    public void removePolicy(int slot) {
        // (a) verify slot is a valid one, corresponding to [1, 2, 3, 4, 5]
        if (slot < 0 || slot > 4) {
            System.out.println("Error! Policy not found on this client.");
            return;
        }
        // (b) set policy to null
        this.policies[slot] = null;
    }
}
