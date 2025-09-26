package OOPS.Polymorphism;

public class poly_bank {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     
		bank b;
		b=new Bob();
		System.out.println("Bob : ROI" +  b.getrateofIntrest());
		
		b=new Canara();
		System.out.println("Canara : ROI" +  b.getrateofIntrest());
		
		b=new SBI();
		System.out.println("SBI : ROI" +  b.getrateofIntrest());
	}

}
