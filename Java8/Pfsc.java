package Java8;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;


public class Pfsc {
 
	
	private String name;
	
	/* Functional interfaces- four types, these are included below
	 * 
	 * Predicate  - boolean result (in built method = test)
	 * 
	 * Consumer   -  no result--(modify the data)  method : accept
	 * 
	 * Function   -  input and output both present inside  : method - apply
	 * 
	 * Supplier  -    no input only supply
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 */


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public static void main(String args[]) {
		
		//Predicate<String> pre = str->str.length()<5;
		//System.out.println(pre.test("raparthisantoh"));
		// Consumer  Represents an operation that accepts a single input argument and returns no
		//  result.
		
		Function<Integer, Integer> fun = a->a*10;
		System.out.println(fun.apply(5));
		
	}
	
}
