package Java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Group words by their first letter.
		 List<String> lis = Arrays.asList("apple", "banana", "apricot", "cheaaarry");
		// Output: {a=[apple, apricot], b=[banana], c=[cherry]
		        lis.stream().collect(Collectors.groupingBy(a->a.charAt(0)));
		        //System.out.println(lis.stream().collect(Collectors.groupingBy(a->a.charAt(0))));
		       // System.out.println(lis.stream().collect(Collectors.groupingBy(a->a.length())));
		        
		        List<Integer> list = Arrays.asList(1,2,3,4);
		        //list.stream().reduce((a,b)->(a+b)).get();
		        
		        list.stream().mapToInt(Integer::intValue).average().getAsDouble();
		        list.stream().mapToInt(Integer::intValue).average().getAsDouble();
		        
		       System.out.println(lis.stream().max(Comparator.comparing(String::length)).get());
		       
	}

}
