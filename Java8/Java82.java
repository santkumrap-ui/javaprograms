package Java8;

import java.util.*;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Java82 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> emp = new ArrayList<Employee>();
		
		         emp.add(new Employee(1,"santosh","physics",1000.00));
		         emp.add(new Employee(2,"kumar","maths",2000.00));
		         emp.add(new Employee(3,"raparthi","english",3000.00));
		         emp.add(new Employee(4,"thop","english",5000.00));
		         
		         
	     // we need to compare the salaries can use Comparator interface which having comparing method
		         
		         Comparator<Employee> comparing = Comparator.comparing(Employee::getSalary);
		         
		       //  we need to group the each departments using grouping by
		         
		  
		         
		   
		       
		    //   System.out.println(test);
		          
		  //     System.out.println(isPrime(10));
		       //prime number, palindrome, fcactorial
		       
		       int n=6;
		       int fact = IntStream.range(1, n).reduce((a,b)->(a*b)).getAsInt();
		       System.out.println(fact);  
		       
		      String str = "madam1";
		     String d= str.toLowerCase();
		     boolean bt = IntStream.rangeClosed(0,d.length()/2).allMatch(a->d.charAt(a)==d.charAt(d.length()-a-1));
		     // System.out.println(bt);  
		     
		     /*flat map examples:
		      As flat Map is used for both mapping and flattering
		      A stream is not a data structure instead it takes input from the Collections, Arrays.
		   Streams don’t change the original data structure, they only provide the result as per the pipelined methods.
		   Collections
		   It stores/holds all the data that the data structure currently has in a particular data structure like Set, List or Map,
		   doesn't use function interface.
		          
		     */
		     
		     List<Integer> list = Arrays.asList(10,20,30,40,50);
		     List<Integer> list1 = Arrays.asList(20,30,40,50);
		     
		     List<List<Integer>> lis = Arrays.asList(list,list1);
		     
		     List<Integer> l = lis.stream().flatMap(a->a.stream()).collect(Collectors.toList());
		     
		   //  List<Integer> l = lis.stream().flatMap(a->a.stream()).collect(Collectors.toList());
		      System.out.println(l);
		     
		     
	}
	
	public static boolean isPrime(int n) {
		return n>2 && IntStream.rangeClosed(2, n).noneMatch(a->n%a==0);
			
	}

}
