package string;

public class String_demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s1="Hi am asfa, and i am working in hcltech",
		s2="HCL",s3="HCL1";
		
		char c = s1.charAt(1);
		System.out.println("posi: "+c);
		
		System.out.println(s2.contains(s3));
		
		boolean b= s2.equals(s3);
		System.out.println(b);
		
		s2= s1.substring(12,16);
		System.out.println(s2);
	}

}
