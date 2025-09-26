package Assignment_quest_AdminLogin;

import java.util.Scanner;

public class Customer_login {
	
	String cust_user;
    String cust_Pass;
    int option;
		// TODO Auto-generated method stub
    
	System.out.println("Welcome to the shopping bazaar");
	Scanner sc= new Scanner(System.in);
	System.out.println("Select your option how you want to login");
	System.out.println("1.Admin Login");
	System.out.println("2.Customer Login");
	option = sc.nextInt();
   
	if (option == 2) {
	    System.out.print("Please enter your username: ");
	    cust_user = sc.next();
	    
       while() {
	    if (cust_user.equals("Khanam")) {
	        System.out.println("Please enter your password");
	         cust_Pass = sc.next();

	        if (cust_Pass.equals("2233")) {
	            System.out.println("Login successful");

	            do {
	                System.out.println("*****Welcome to the shopping bazar*****");
	                System.out.println("Select the option from the Dashboard");
	                System.out.println("1. Clothes");
	                System.out.println("2. Mobile");
	                System.out.println("3. Laptop");
	                System.out.println("4. Accessories");
	                System.out.println("5. Sunglasses");
	                System.out.println("6. T-shirt");
	                
	                Cust_option = sc.nextInt();

	                if (Admin_option == 1) {
	                    System.out.print("Enter the product name: ");
	                    product_name = sc.next();
	                    System.out.print("Enter the Brand name: ");
	                    brand_name = sc.next();
	                    System.out.print("Unit price: ");
	                    unit_pri = sc.nextInt();
	                    System.out.print("Stock: ");
	                    stock = sc.nextInt();

	                    System.out.println("Item Successfully added to the cart");
	                }

	                switch (Admin_option) {
	                    case 1:
	                        System.out.println(Admin_option);
	                        break;
	                    case 2:
	                        display(product_name, brand_name, unit_pri, stock);
	                        break;
	                       
                         default:
                             System.out.println("Invalid option. Try again.");
		                }

	            } while (Admin_option != 3);

	        } else {
	            System.out.println("Please enter the correct username");
	      } 
	  }
	         
	     else {
	        System.out.println("Please enter the correct password");
	    }
	}
 }
}
public static void display(String pd, String bd, int UP, int stock) {
	
    System.out.println("----- Product Details -----");
    System.out.println("Product Name: " + pd);
    System.out.println("Brand Name: " + bd);
    System.out.println("Unit Price: " + UP);
    System.out.println("Stock: " + stock);
}
}


}
