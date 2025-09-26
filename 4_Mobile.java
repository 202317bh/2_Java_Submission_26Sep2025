package oops_class_obj;

public class Mobile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
   Product samsung = new Product();
   samsung.brand_name= "samsung";
   samsung.nops= 125;
   samsung.price=15000;
   samsung.brand_name="samsung_galaxys21";
   
   samsung.total();
   
   Product redmi= new Product();
   redmi.brand_name= "redmi";
   redmi.nops= 125;
   redmi.price=17000;
   redmi.brand_name="redmi note9 pro";
   
   redmi.total();
   
   Product realme= new Product();
   realme.brand_name= "redmi";
   realme.nops= 125;
   realme.price=16000;
   realme.brand_name="realme 5s";
   
   realme.total();
   
   Product vivo= new Product();
   vivo.brand_name= "redmi";
   vivo.nops= 125;
   vivo.price=14000;
   vivo.brand_name="vivo_T4_5g";
   
   vivo.total();
   
   

   if (samsung.mobile_total > redmi.mobile_total &&
		    samsung.mobile_total > realme.mobile_total &&
		    samsung.mobile_total > vivo.mobile_total) {

		    System.out.println(samsung.brand_name + "\nHighest total amount: " + samsung.mobile_total);

		} else if (redmi.mobile_total > realme.mobile_total &&
		           redmi.mobile_total > vivo.mobile_total &&
		           redmi.mobile_total > samsung.mobile_total) {

		    System.out.println(redmi.brand_name + "\nHighest total amount: " + redmi.mobile_total);

		} else if (realme.mobile_total > vivo.mobile_total &&
		           realme.mobile_total > samsung.mobile_total &&
		           realme.mobile_total > redmi.mobile_total) {

		    System.out.println(realme.brand_name + "\nHighest total amount: " + realme.mobile_total);

		} else {
		    System.out.println(vivo.brand_name + "\nHighest total amount: " + vivo.mobile_total);
		}

         
   	}

}


