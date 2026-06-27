package com.wipro.bank.acc;

public abstract class Account {
	public int tenure;
	public float principal;
	public float rateOfIntrest;
	public void setIntrest(int age,String gender) {
		if(age>=1&&age<60 && gender.equalsIgnoreCase("Male")) {
			this.rateOfIntrest=(float)9.8;
		}
		else if(age>=60&& gender.equalsIgnoreCase("Male")) {
			this.rateOfIntrest=(float)10.5;
		}
		else if(age<58&& gender.equalsIgnoreCase("Female")) {
			this.rateOfIntrest=(float)10.2;
		}
		else if(age>=58&& gender.equalsIgnoreCase("Female")) {
			this.rateOfIntrest=(float)10.8;
		}
		else {
			System.out.println("Intrest is not applicable for this age");
		}
	}
	public float calculateMaturityAmount(float totalPrincipleDeposited,float maturityInterest) {
		float totalSum=totalPrincipleDeposited + maturityInterest;
		return totalSum;
	}
		public abstract float calculateInterest();
	public abstract float calculateAmountDeposited();
	

}