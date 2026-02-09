package entities;

public abstract class TaxPayer {
    private String name;
    private double anualIncome;

    public TaxPayer(){
    }

    public TaxPayer(String name, double anuallncome) {
        this.name = name;
        this.anualIncome = anuallncome;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getAnuallncome() {
        return anualIncome;
    }

    public void setAnuallncome(double anuallncome) {
        this.anualIncome = anuallncome;
    }

    public abstract double tax();
}
