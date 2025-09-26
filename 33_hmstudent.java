package Collection;

public class hmstudent {
  
	String sname;
	int eid;
	int age;
	
	// parameterised constructor
	
	public hmstudent(String sname, int eid, int age) {
		this.sname = sname;
		this.age= age;
		this.eid= eid;
		
		// system.out.println("In const " + sname + " " + id + " " + age);
	}
	
	public void display() {
		System.out.println(sname+ " " + eid + " " + age);
	}
}
