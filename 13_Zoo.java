package OOPS.inheritance;

public class Zoo {
	public static void main(String[] args) {
		
		Cat c1= new Cat();
		c1.meow();
		
		Dog d1=new Dog();
		d1.bark();
		
		Animals a1= new Animals();
		a1.no_of_leg=4;
		a1.eat();
		a1.sleep();
	}

}
