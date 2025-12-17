public class CommissionApplicant extends Applicant {

    private double grossSales;
    private double commissionRate;

    public CommissionApplicant(String firstName, String lastName, String sin,
                               double grossSales, double commissionRate) {
        super(firstName, lastName, sin);

        if (grossSales <= 0 || commissionRate <= 0)
            throw new IllegalArgumentException("Invalid sales or commission rate");

        this.grossSales = grossSales;
        this.commissionRate = commissionRate;
    }

    public double getGrossSales() {
        return grossSales;
    }

    public void setGrossSales(double grossSales) {
        if (grossSales <= 0)
            throw new IllegalArgumentException("Invalid sales");
        this.grossSales = grossSales;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    public void setCommissionRate(double commissionRate) {
        if (commissionRate <= 0)
            throw new IllegalArgumentException("Invalid commission rate");
        this.commissionRate = commissionRate;
    }

    // Overridden earnings method
    @Override
    public double earnings() {
        return grossSales * commissionRate;
    }

    @Override
    public String toString() {
        return "Commission Applicant: " + getFirstName() + " " + getLastName()
                + " | Earnings: $" + earnings();
    }
}
