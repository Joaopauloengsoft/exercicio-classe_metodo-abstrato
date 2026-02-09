package entities;

public class Company extends TaxPayer {
    private int numberOfEmployees;

    public Company(){
        super();
    }

    public Company(int numberOfEmployees) {
        this.numberOfEmployees = numberOfEmployees;
    }

    public Company(String name, double anualIncome, int numberOfEmployees) {
        super(name, anualIncome);
        this.numberOfEmployees = numberOfEmployees;
    }

    public int getNumberOfEmployees() {
        return numberOfEmployees;
    }

    public void setNumberOfEmployees(int numberOfEmployees) {
        this.numberOfEmployees = numberOfEmployees;
    }

    @Override
    public double tax() {
    double basicTax;
    if (numberOfEmployees >10){
        basicTax = this.getAnuallncome() * 0.14;
    }
    else {
        basicTax = this.getAnuallncome() * 0.16;
    }
    return basicTax;
    }

    @Override
    public String toString() {
        return this.getName() + ": $ " + String.format("%.2f", tax());
    }
}
