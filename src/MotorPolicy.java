public class MotorPolicy extends Policy{
    // CLASS ATTRIBUTES
    private double vehicleValue;
    private int yearsNoClaims;

    public MotorPolicy(String policyId, String providerName, double coverageAmount,
                       double vehicleValue, int yearsNoClaims) {
        // apply superclass constructor first
        super(policyId, providerName, coverageAmount);
        // declare all "MotorPolicy" subclass specific attributes
        this.setVehicleValue(vehicleValue);
        this.setYearsNoClaims(yearsNoClaims);
    }

    // METHODS
    // :Getter() Methods
    public double getVehicleValue(){return this.vehicleValue;}
    public int getYearsNoClaims(){return this.yearsNoClaims;}

    // :Setter() Methods
    public void setVehicleValue(double vehicleValue) {this.vehicleValue = vehicleValue;}
    public void setYearsNoClaims(int yearsNoClaims) {
        assert (yearsNoClaims >= 0);
        this.yearsNoClaims = yearsNoClaims;
    }

    // INHERITED METHODS
    @Override
    public double monthlyPremium() {
        // calculate and return coverage using formula
        // + apply clamping of yearsNoClaims by using a Math.min(a,b) function
        double premium;
        try {
            premium = ((this.getCoverageAmount() * 0.004) + (this.getVehicleValue() * 0.002)) * (1 - (Math.min(5, this.getYearsNoClaims()) * 0.10));
        }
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
        "VehicleValue: " + getVehicleValue() + "\n" +
        "YearsNoClaims: " + getYearsNoClaims();
    }
}
