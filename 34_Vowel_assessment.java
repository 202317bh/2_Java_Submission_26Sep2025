package Assignment_quest;

import java.util.Scanner;

public class Vowel_assessment {
  
	public static void main(String[] args) {
		
		String V="";
		String NV="";
		String user;
		int count=0;
		int NonVowelCou=0;
		
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter your string: ");
		user=sc.next();
		

           for (int i = 0; i < user.length(); i++) {
           char str = user.charAt(i);
           count= user.length();
            
		if(str=='a'||str =='e'||str=='i'||str=='o' ||str=='u'||
		   str=='A'||str=='E'||str=='I'||str=='O'||str=='U') {
			 V=V+str;
			
			
		    }
		
		else if(str!='a' ||str !='e'||str!='i'||str!='o' ||str!='u'||
		   str!='A'||str!='E'||str!='I'||str!='O'||str!='U') {
			NV=NV+str;
			NonVowelCou=NV.length();			
			
		    	
		    }
		}
           System.out.println("Print the Vowels: " + V);
           System.out.println("Print the non-Vowels: "+ NV);
           System.out.println("The total count of non-vowels: " +NonVowelCou);
           System.out.print("The total count is: " +count);
	}
}
