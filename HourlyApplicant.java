public class HourlyApplicant extends Applicant {

    private double wage;
    private double hours;

    public HourlyApplicant(String firstName, String lastName, String sin,
                           double wage, double hours) {
        super(firstName, lastName, sin);

        if (wage <= 0 || hours <= 0)
            throw new IllegalArgumentException("Wage and hours must be greater than zero");

        this.wage = wage;
        this.hours = hours;
    }

    public double getWage() {
        return wage;
    }

    public void setWage(double wage) {
        if (wage <= 0)
            throw new IllegalArgumentException("Invalid wage");
        this.wage = wage;
    }

    public double getHours() {
        return hours;
    }

    public void setHours(double hours) {
        if (hours <= 0)
            throw new IllegalArgumentException("Invalid hours");
        this.hours = hours;
    }

    // Overridden earnings method
    @Override
    public double earnings() {
        return wage * hours;
    }

    @Override
    public String toString() {
        return "Hourly Applicant: " + getFirstName() + " " + getLastName()
                + " | Earnings: $" + earnings();
    }
}
