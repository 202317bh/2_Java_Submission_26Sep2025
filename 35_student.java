package Collection;

public class student {
   
	public int id;
	public String name;
	
	public student(String name1, int id1) {
		
		this.name= name1;
		this.id=id1;
		
	}
	
	public student() {
		
	}
	public void display() {
		System.out.println("Name : " + this.name + " ID : " + this.id);
	}
}
