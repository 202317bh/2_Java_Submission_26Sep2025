package Collection;

import java.util.HashMap;
import java.util.Map;

public class hashmap1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  
		Map<Integer, String> employeeMap = new HashMap<>();
		// Add key-value pairs to the map
		employeeMap.put(101, "Ram");
		employeeMap.put(99, "sita");
		employeeMap.put(1001, "Dency");
		employeeMap.put(7, "Kavya");
		
		// print the map
		System.out.println(" Employee Map: " + employeeMap);
		System.out.println(" enteryset: " + employeeMap.entrySet());
		System.out.println(" keyset: " + employeeMap.keySet());
		
		// Access value using key
		System.out.println("Employee with ID 99: " + employeeMap.get(99));
		
		// Remove a key-value pair
		employeeMap.remove(1001);
		
		// check if a key or value exists
		System.out.println("Contains key 1001 " + employeeMap.containsKey(1001));
		System.out.println("Employee with ID 99: " + employeeMap.containsValue("sita"));
		
		// Iteration through entries
		System.out.println("\nAll Employee: ");
		for (Integer id : employeeMap.keySet()) {
			System.out.println("ID: " +id + ", Name: " +employeeMap.get(id));
		}
	}

}
