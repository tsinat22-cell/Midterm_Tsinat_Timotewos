public abstract class Applicant {

    private String firstName;
    private String lastName;
    private String socialInsuranceNumber;


    public Applicant(String firstName, String lastName, String socialInsuranceNumber) {
        if (firstName == null || firstName.isEmpty()
                || lastName == null || lastName.isEmpty()
                || socialInsuranceNumber == null || socialInsuranceNumber.isEmpty()) {
            throw new IllegalArgumentException("Fields cannot be empty");
        }

        this.firstName = firstName;
        this.lastName = lastName;
        this.socialInsuranceNumber = socialInsuranceNumber;
    }


    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.isEmpty())
            throw new IllegalArgumentException("First name cannot be empty");
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.isEmpty())
            throw new IllegalArgumentException("Last name cannot be empty");
        this.lastName = lastName;
    }

    public String getSocialInsuranceNumber() {
        return socialInsuranceNumber;
    }

    public void setSocialInsuranceNumber(String socialInsuranceNumber) {
        if (socialInsuranceNumber == null || socialInsuranceNumber.isEmpty())
            throw new IllegalArgumentException("SIN cannot be empty");
        this.socialInsuranceNumber = socialInsuranceNumber;
    }


    public abstract double earnings();
}
