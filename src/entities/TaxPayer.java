package entities;

public class TaxPayer {

	private double salaryIncome;
	private double servicesIncome;
	private double capitalIncome;
	private double healthSpending;
	private double educationSpending;

	public TaxPayer() {

	}

	public TaxPayer(double salaryIncome, double servicesIncome, double capitalIncome, double healthSpending,
			double educationSpending) {
		this.salaryIncome = salaryIncome / 12;
		this.servicesIncome = servicesIncome;
		this.capitalIncome = capitalIncome;
		this.healthSpending = healthSpending;
		this.educationSpending = educationSpending;
	}

	@Override
	public String toString() {
		return String.format("Imposto bruto total: %.2f%n  ", +grossTax())
				+ String.format("Abatimento:          %.2f%n  ", +taxRebate())
				+ String.format("Imposto devido:      %.2f%n  ", +netTax());

	}

	public double salaryTax() {

		if (salaryIncome < 3000.0) {
			return (0.00);
		} else if (salaryIncome < 5000.0) {
			return (salaryIncome * 0.1) * 12;
		} else {
			return (salaryIncome * 0.2) * 12;
		}
	}

	public double servicesTax() {
		return this.servicesIncome * 0.15;
	}

	public double capitalTax() {
		return this.capitalIncome * 0.2;
	}
	// Imposto sobre receita bruta

	public double grossTax() {
		return salaryTax() + servicesTax() + capitalTax();
	}
	// Abatimento

	public double taxRebate() {
		double totalSpending = healthSpending + educationSpending;
		double maxRebate = grossTax() * 0.3;
		return (totalSpending < maxRebate) ? totalSpending : maxRebate;
	}
	// Imposto devido

	public double netTax() {
		return grossTax() - taxRebate();

	}

}
