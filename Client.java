package Aggregation;

import java.util.ArrayList;

public class Client {
	private String name;
	private String phone;

	private ArrayList<Account> accounts;
	
	public Client(String name, String phone) {
		this.name = name;
		this.phone = phone;
		accounts = new ArrayList<Account>();
		
	}
	
	public void addAccount(Account account) {
		
		this.accounts.add(account);
		
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setPhone(String phone) {
		this.phone = phone;
	}
	
	public String getName() {
		return this.name;
	}
	
	public String getPhone() {
		return this.phone;
	}
	
	public String getAccountsString() {
		
		String result ="";
		for (Account a: this.accounts)
			result = result + a.toString() +"\n";
		
		return result;
	}
	
	public double getTotalBalance() {
		
		double total =0;
		for (Account account: accounts) {
			total = total + account.getBalance();
		}
		return total;
	}

}
