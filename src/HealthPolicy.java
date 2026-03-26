public class HealthPolicy extends Policy{
    // CLASS ATTRIBUTES
    private int age;
    private boolean preExisting;

    public HealthPolicy(String policyId, String providerName, double coverageAmount,
                        int age, boolean preExisting) {
        // apply superclass constructor first
        super(policyId, providerName, coverageAmount);
        // declare all "HealthPolicy" subclass specific attributes
        this.setAge(age);
        this.setPreExisting(preExisting);
    }

    // METHODS
    // :Getter() Methods
    public int getAge(){return this.age;}
    public boolean getPreExisting(){return this.preExisting;}

    // :Setter() Methods
    public void setAge(int age) {
        // enforce rule that age must be non-negative to be valid
        assert (age >= 0);
        this.age = age;
    }
    public void setPreExisting(boolean preExisting) {
        this.preExisting = preExisting;
    }

    // INHERITED METHODS
    @Override
    public double monthlyPremium() {
        double premium;
        float ageFactor;
        // declare "ageFactor" based on age
        if (0 <= age && age < 40){
            ageFactor = 1f;
        }else if (40 <= age && age < 60){
            ageFactor = 1.5f;
        }else if (60 <= age) {
            ageFactor = 2f;
        }else{
            // guarantees ageFactor is initialized to something
            ageFactor = 1f;
        }

        // calculate and return coverage using formula
        // add 20% increase if "pre-existing"

        try {
            premium = (this.getCoverageAmount() * 0.005 * ageFactor) * (this.getPreExisting() ? 1.20: 1);        }
        catch (ArithmeticException e) {
            System.out.println("Error! Something went wrong with the arithmetic of the monthly premium!");
            return -1;
        }

        return premium;
    }

    // OVERRIDE METHODS
    @Override
    public String toString(){
        // use super.toString() to reuse it's formatting in this .toString() method
        // (then include all extra attributes from this concrete class)
        return
        super.toString() + "\n" +
        "Age: " + getAge() + "\n" +
        "PreExisting: " + getPreExisting();
    }
}
