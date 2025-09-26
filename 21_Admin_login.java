package Assignment_quest_AdminLogin;

import java.util.Scanner;

public class Admin_login {
	public static void main(String[] args) {
		 
		String product_name = null;
	    String brand_name = null;
	    int unit_pri = 0;
	    int stock = 0;
	    int Admin_option;
	    int option;
	    String user;                                                   //    String exp_AdmUser;
	    String Pass = ""; 
    
	    System.out.println("Welcome to the shopping bazaar");
		Scanner sc= new Scanner(System.in);
		System.out.println("Select your option how you want to login");
		System.out.println("1.Admin Login");
		System.out.println("2.Customer Login");
		option = sc.nextInt();

		
		if (option == 1) {
		    System.out.print("Please enter your admin username: ");
		    user = sc.next();
		    
           while() {
		    if (user.equals("Asfa")) {
		        System.out.println("Please enter your password");
		         Pass = sc.next();

		        if (Pass.equals("1234")) {
		            System.out.println("Login successful");

		            do {
		                System.out.println("*****Welcome to the Admin Dashboard*****");
		                System.out.println("Select the option from the Dashboard");
		                System.out.println("1. Add Product");
		                System.out.println("2. Display Products");
		                System.out.println("3. Exit");

		                Admin_option = sc.nextInt();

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
