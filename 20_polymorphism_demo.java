package OOPS.Polymorphism;

public class polymorphism_demo {
   
	int add(int a, int b) {
		System.out.println("add method with 2 input parameter");
		return(a+b);
	}
	
	int add(int a, int b, int c) {
		System.out.println("add method with 3 input parameter");
		return(a+b+c);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        polymorphism_demo obj= new polymorphism_demo();
        System.out.println(obj.add(5, 10));
        System.out.println(obj.add(4, 7, 9));
	}

}
