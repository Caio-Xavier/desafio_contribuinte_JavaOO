package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.TaxPayer;

public class Program {

	public static void main(String[] args) {

		// Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in).useLocale(Locale.US);
		List<TaxPayer> list = new ArrayList<>();

		System.out.print("Quantos contribuintes você vai digitar? ");
		int n = sc.nextInt();
		System.out.println();
		for (int i = 0; i < n; i++) {
			// System.out.println();
			System.out.printf("Digite os dados do " + (i + 1) + "º contribuinte:\n ");
			System.out.println();
			System.out.print("Renda anual com salário: ");
			double salaryIncome = sc.nextDouble();
			System.out.print("Renda anual com pretação de serviços: ");
			double servicesIncome = sc.nextDouble();
			System.out.print("Renda anual com ganhos de capital: ");
			double capitalIncome = sc.nextDouble();
			System.out.print("Gastos médicos: ");
			double healthSpending = sc.nextDouble();
			System.out.print("Gastos educacionais: ");
			double educationSpending = sc.nextDouble();
			list.add(new TaxPayer(salaryIncome, servicesIncome, capitalIncome, healthSpending, educationSpending));
			// System.out.print(list.toString());
			System.out.println();
		}
		System.out.println();
		int i = 0;
		for (TaxPayer taxPayer : list) {
			System.out.println();
			System.out.printf("Resumo do " + (i + 1) + "º contribuinte:\n ");
			System.out.println(taxPayer);
			i++;
		}
		sc.close();
	}
}

	
