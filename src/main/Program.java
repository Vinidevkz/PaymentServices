package main;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

import model.entities.Contract;
import model.entities.Installment;
import model.services.ContractService;
import model.services.PaypalService;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		//
		
		System.out.println("Entre com os dados do contrato: ");
		
		System.out.print("Número: ");
		Integer numContrato = sc.nextInt();	
		
		System.out.print("Data (dd/MM/yyyy)");
		LocalDate data = LocalDate.parse(sc.next(), fmt);
		
		System.out.print("Valor do contrato : ");
		Double valor = sc.nextDouble();
			
		Contract contract = new Contract(numContrato, data, valor);
		
		
		System.out.print("Entre com o número de parcelas: ");
		Integer numParcelas = sc.nextInt();
		
		ContractService contractService = new ContractService(new PaypalService());
		
		contractService.processContract(contract, numParcelas);

		System.out.println("Parcelas: ");
		
		for(Installment i : contract.getInstallments()) {
			System.out.println(i);
		}
		
		sc.close();
	}

}
