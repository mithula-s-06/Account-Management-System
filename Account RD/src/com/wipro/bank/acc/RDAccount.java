package com.wipro.bank.acc;

public class RDAccount extends Account {
	public RDAccount(int tenure,float principal) {
		super();
		this.tenure=tenure;
		this.principal=principal;
	}
@Override
public float calculateAmountDeposited() {
	float total=principal*tenure*12;
	return total;
}
@Override
public float calculateInterest() {
	float p = principal;
    float r = rateOfIntrest / 100.0f;
    float n = 4.0f;
    int months = tenure * 12;
    double maturityAmount = 0;
    for (int i = 1; i <= months; i++) {
        int remainingMonths = months - i + 1;
        double t = remainingMonths / 12.0;
        maturityAmount += p * Math.pow(1 + (r / n), n * t);
    }
    return (float)(maturityAmount - calculateAmountDeposited());
}
}