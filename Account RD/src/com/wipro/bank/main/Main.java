package com.wipro.bank.main;
import com.wipro.bank.exception.BankValidationException;
import com.wipro.bank.service.BankService;
import java.util.Scanner;
public class Main {
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		try {
		System.out.print("Enter tenure: ");
		int tenure=sc.nextInt();
		System.out.print("Enter principal amount: ");
		float principal=sc.nextFloat();
		System.out.print("Enter age: ");
		int age=sc.nextInt();
		sc.nextLine();
		System.out.print("Enter gender: ");
		String gender=sc.nextLine();
		BankService bs=new BankService();
		bs.calculate(principal, tenure, age, gender);
		}
		catch(BankValidationException e) {
			System.out.println(e);
		}
		finally {
		sc.close();
		}
	}
}
