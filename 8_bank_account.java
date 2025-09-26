package OOPS.encapsulation;

public class bank_account {
    
	private int acc_no;
	private int balance;
	private String name;
	
	public int getAcc_no() {
		return acc_no;
	}
	public void setAcc_no(int acc_no) {
		this.acc_no=acc_no;
	}
	public int getbalance() {
		return balance;
		
	}
	public void setbalance(int balance) {
		if(balance >0)
		this.balance=balance;
		else
			System.out.println("Invalid Balance value");
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name= name;
	}
	 
}

