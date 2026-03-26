public class HomePolicy extends Policy{
    // CLASS ATTRIBUTES
    private double propertySqm;
    private boolean floodRisk;

    public HomePolicy(String policyId, String providerName, double coverageAmount,
                      double propertySqm, boolean floodRisk) {
        // apply superclass constructor first
        super(policyId, providerName, coverageAmount);
        // declare all "HomePolicy" subclass specific attributes
        this.setPropertySqm(propertySqm);
        this.setFloodRisk(floodRisk);
    }

    // METHODS
    // :Getter() Methods
    public double getPropertySqm(){return this.propertySqm;}
    public boolean getFloodRisk(){return this.floodRisk;}

    // :Setter() Methods
    public void setPropertySqm(double propertySqm) {
        // property per m^2 cannot be non-zero or -ve
        assert (propertySqm > 0);
        this.propertySqm = propertySqm;
    }
    public void setFloodRisk(boolean floodRisk) {this.floodRisk = floodRisk;}

    // INHERITED METHODS
    @Override
    public double monthlyPremium() {
        // calculate and return coverage using formula
        // + add 30% charge if flood risk exists
        double premium;
        try {
            premium = this.getCoverageAmount() * 0.003 * (this.getPropertySqm() / 50) * (this.getFloodRisk() ? 1.3 : 1);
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
        "PropertySqm: " + getPropertySqm() + "\n" +
        "FloodRisk: " + getFloodRisk();
    }
}
