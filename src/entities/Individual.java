package entities;

public class Individual extends TaxPayer {
    private double healthExpenditures;

    public Individual() {
        super();
    }

    public Individual(double healthExpenditures) {
        this.healthExpenditures = healthExpenditures;
    }

    public Individual(String name, double anualIncome, double healthExpenditures) {
        super(name, anualIncome);
        this.healthExpenditures = healthExpenditures;
    }

    public double getHealthExpenditures() {
        return healthExpenditures;
    }

    public void setHealthExpenditures(double healthExpenditures) {
        this.healthExpenditures = healthExpenditures;
    }

    @Override
    public double tax() {
        double basicTax;
        if (this.getAnuallncome() < 20000) {
            basicTax = this.getAnuallncome() * 0.15;
        }
        else {
            basicTax = this.getAnuallncome() * 0.25;
        }
        basicTax -= (this.getHealthExpenditures() * 0.5);
        if (basicTax < 0) {
            basicTax = 0;
        }
        return basicTax;
    }

    @Override
    public String toString() {
        return this.getName() + ": $ " + String.format("%.2f", tax());
    }
}
