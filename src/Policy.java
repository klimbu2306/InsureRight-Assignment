public abstract class Policy {
    // CLASS ATTRIBUTES
    // hide attributes to make direct access or modification illegal
    private String policyId;
    private String providerName;
    private double coverageAmount;

    // CLASS CONSTRUCTOR
    public Policy(String policyId, String providerName, double coverageAmount) {
        // init class attributes when instantiating, enforcing all formatting rules
        this.setPolicyId(policyId); // use :set<>() to enforce "PL-XXXX" format
        this.setProviderName(providerName); // may have formatting rules in the future...
        this.setCoverageAmount(coverageAmount); // use :set<>() to enforce +ve values
    }

    // ABSTRACT METHODS
    public abstract double monthlyPremium();

    // CONCRETE METHODS
    // :Getter() Methods
    public String getPolicyId(){return this.policyId;}
    public String getProviderName(){return this.providerName;}
    public double getCoverageAmount(){return this.coverageAmount;}

    // :Setter() Methods
    public void setPolicyId(String policyId){
        // force regex rule of "PL-dddd" where d is any valid digit
        assert policyId.matches("^PL-(\\d{4})$");
        this.policyId = policyId;
    }
    public void setProviderName(String providerName) {
        this.providerName = providerName;
    }
    public void setCoverageAmount(double coverageAmount){
        // valid coverageAmount must be +ve, hence it can't be zero or -ve
        assert (coverageAmount > 0);
        this.coverageAmount = coverageAmount;
    }

    // OVERRIDE METHODS
    @Override
    public String toString(){
        // return class info + attributes when read a string
        return
        "[" + getClass().getName() +"]\n" +
        "PolicyId: " + getPolicyId() + "\n" +
        "ProviderName: " + getProviderName() + "\n" +
        "CoverageAmount: " + getCoverageAmount();
    }
}