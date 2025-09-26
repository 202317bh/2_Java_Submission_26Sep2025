package OOPS.Classes_object;

public class Student_admission {
	


		// TODO Auto-generated method stub
		
		public int id;
		public float english, maths,avg;
		public String name;
		
		
		public Student_admission(String name, int id, float english, float maths) 
		{
			this.name= name;
			this.english=english;
			this.maths= maths;
			this.id= id;
		}		
			
		
		
		public void calc_avg() {
			avg= (float)((english+maths)/2.0);
		
         }
		public void display_avg() {
			System.out.println("Name :" +name+"\n Average = "+avg);
		}

 }

