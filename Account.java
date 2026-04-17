package Aggregation;

public class Account {
	
	private String accountNumber;
	private Double balance;
	private boolean saving; // a saving account or not
	
	public Account(String number, Double balance, boolean saving) {
		this.accountNumber = number;
		this.saving = saving;
		this.balance = balance;
	}
	
	public String getNumber() {
		return this.accountNumber;
	}
	
	public Double getBalance() {
		return this.balance;
	}
	public String toString() {
		String type;
		if (this.saving ==true)
			type = "Saving Account";
		else
			type ="Normal Account";
		return "Number : " + this.accountNumber + " | " + type+ " | Balance : " + String.valueOf(this.balance);
	}

}
