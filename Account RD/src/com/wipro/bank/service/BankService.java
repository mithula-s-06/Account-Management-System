package com.wipro.bank.service;

import com.wipro.bank.exception.BankValidationException;
import com.wipro.bank.acc.*;

public class BankService {
	public boolean validateData(float principal, int tenure, int age, String gender) throws BankValidationException {
		if(principal<500) 
			throw new BankValidationException();
		if(tenure!=5&&tenure!=10) 
			throw new BankValidationException();
		if(!(gender.equalsIgnoreCase("Male")||gender.equalsIgnoreCase("Female"))) 
			throw new BankValidationException();
		if(age<1||age>100) 
			throw new BankValidationException();
		return true;
	}
	public void calculate(float principal, int tenure, int age,String gender) throws BankValidationException {
	    validateData(principal,tenure,age,gender);
			RDAccount rd=new RDAccount(tenure, principal);
			rd.setIntrest(age,gender);
			float calculatedInterest=rd.calculateInterest();
			float amountDeposited=rd.calculateAmountDeposited();
			System.out.println("Calculated interest: "+calculatedInterest);
			System.out.println("Amount deposited: "+amountDeposited);
			System.out.println("Maturity amount: "+rd.calculateMaturityAmount(amountDeposited,calculatedInterest));
	}
}
