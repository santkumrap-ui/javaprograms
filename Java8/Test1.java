package Java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "santosht";
		
		Character ch  = str.chars().mapToObj(a->(char) a).collect(Collectors.
				groupingBy(Function.identity(), Collectors.counting())).entrySet().stream().
		filter(a->a.getValue()==1).skip(1).findFirst().get().getKey();
		
		//System.out.println(ch);
		
		
		Map<Character, Long> test = str.chars().mapToObj(a->(char) a).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
		//System.out.println(test);
		
		List<String> list = Arrays.asList("santosh","kumar","raparthi");
		
		  
		  Comparator comparing = Comparator.comparing(Employee::getSalary);
		  
		           //   Map<>        list.stream().collect(Collectors.groupingBy(a->a.getDept(), Collectors.reducing(BinaryOperator.maxBy(comparing)));
		  
		  List li = list.stream().sorted(Comparator.reverseOrder()).toList();
		      Map<Character, List<String>> test1 = list.stream().collect(Collectors.groupingBy(a->a.charAt(0)));
		 
		      String str1 = list.stream().max(Comparator.comparing(String::length)).get();
		      
		      
		      
		      List<Integer> l = Arrays.asList(1,2,3,4,5);
		       Double i = l.stream().mapToDouble(Integer::intValue).average().getAsDouble();
		     //  System.out.println(i); 
		      
		      
	}

}
