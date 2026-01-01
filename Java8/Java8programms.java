package Java8;
import java.util.*;

import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;
public class Java8programms {

	    public static void main(String args[]) {
		//   List<Integer> list = Arrays.asList(10,20,4,20,12,3,4,5,6,7,8);
		   List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,0,4,0,9,0);
		   List<String> str = Arrays.asList("kumar", "santosh", "goodte","neednnn help");
		     System.out.println(list.stream().collect(Collectors.partitioningBy(a->a%2==0)));
		       List<Integer> lis= list.stream().filter(a->a%2==0).collect(Collectors.toList());
		     //  System.out.println(lis);
		       List<Integer> lis1= list.stream().filter(a->a%2!=0).collect(Collectors.toList());
		       //System.out.println("even numbers:"+ lis+ " " + "odd numbers are"+ lis1);
		         List<Integer> collect = Stream.concat(list.stream().filter(a->a!=0), list.stream().filter(a->a==0)).toList();
		        // System.out.println(collect);
		         
		       //  List<String> str1= Arrays.asList("kumar","santosh","raparthi");
		         
		        // String res = list.stream().max(Comparator.comparing(String::length)).get();
		         // take average  
		         
		         List<Employee> list1 = List.of(new Employee("sai", 97), new Employee("kumar",98));
		         
		             Double age = list1.stream().mapToInt(a->a.getId()).average().getAsDouble();
		           //  System.out.println(age);
		             
		         String tr= "santosh";
		         
		         Map<Character, Long> ch = tr.chars().mapToObj(a->(char) a).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		         System.out.println(ch);
		           
		 
		                 Map<Boolean, List<Integer>> test = list.stream().collect(Collectors.partitioningBy(a->a%2==0));
		                // System.out.println(test);
		    //   System.out.println(lis1);
		     Set<String> set = new HashSet();
		    // List<Integer> l= list.stream().filter(a->!set.add(a)).collect(Collectors.toList());
		     List<Integer> l1= list.stream().distinct().collect(Collectors.toList());
		    // List<String> str1= str.stream().distinct().collect(Collectors.toList());
		     List<String> l2= str.stream().filter(a->!set.add(a)).collect(Collectors.toList());
		   // Map<Object, Long> count=  str.stream().filter(a->a.length()).collect(Collectors.groupingBy(a->a, Collectors.counting()));
		   
		    // Map<Object, Long> listr = str.stream().filter(a->a.length()>1).peek(a->a.length());
		     //  Map<String, Map<Object, List<String>>> i = str.stream().collect(Collectors.
		      //                  		    groupingBy(Function.identity(), Collectors.groupingBy(a->a.length())));
		     
		     Map<String, Long> i = str.stream().collect(Collectors
				                  		    .groupingBy(Function.identity(), Collectors.counting()));
		 //   For count of each word in a string 
		  //   Map<Emploee, List<String>> size = str.stream().collect(Collectors.groupingBy(a->a.length()));
 	           //              System.out.println(size);
		     
		     String str12= "santosh kumar";
		   //  The Stream. of() method is used to create a sequential Stream from a given set of values or from an array.
		      String rest =  Stream.of(str12.split(" ")).map(a-> new StringBuilder().append(a).
		    		  reverse()).collect(Collectors.joining(" "));
		    System.out.println(rest);
		      
		    
	                //entrySet().stream()
		    		  //.filter(a->a.getValue()==1).limit(6).findFirst().get().getKey();
		            //.entrySet().stream().filter(a->a.getValue()==1).findFirst().get().getKey();
		         // System.out.println(s);
		           
		     //   Integer k=  list.stream().sorted(Comparator.reverseOrder()).skip(3).findFirst().get();
		        
		   //     System.out.println(k);
	    }
	
}
