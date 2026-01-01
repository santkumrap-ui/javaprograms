package Java8;
import java.util.*;

import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Pro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="madam";
//		String rev ="";
//		for(int i=s.length()-1; i>=2; i--) {
		
//		  Character ch  = s.chars().mapToObj(a-> (char) a).collect(Collectors.groupingBy(Function.identity(),
//				  LinkedHashMap::new,Collectors.counting())).entrySet().stream().filter(a->a.getValue()>1).map(a->a.getValue()).skip(1).findFirst().get();
		  
//			
//			rev = rev+s.charAt(i);
//		}
//  if(s.equals(rev)) {
//	  
//	  System.out.println("palindrome");
//  }else {
//	  
//	  System.out.println("not a palindrome");
//  }
      Character ch1 = s.chars().mapToObj(a-> (char)a).
    		  collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, 
    				  Collectors.counting())).entrySet().stream().filter(a->a.getValue()>1).map(a->a.getKey()).skip(1).findFirst().get();
      
      System.out.println(ch1);
  
          
  
  
  
	}

}
