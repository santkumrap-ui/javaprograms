package Java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Emploee {

	public static void main(String[] args) {
//		List<Employee> list = Arrays.asList(new Employee(1,"santosh", "iit",1000d),
//				new Employee(2,"kumar", "nit",2000d),
//				new Employee(3,"raparthi", "iiit",3000d),
//				new Employee(4, "talent", "vit",7000d));
//		
//		Map<String, Optional<Employee>> map = list.stream().collect(Collectors.groupingBy(Employee::getDepartment, 
//				Collectors.maxBy(Comparator.comparing(Employee::getSalary))));
//		System.out.println(map);
//		
//		List<Employee> list1 = list.stream().sorted(Comparator.comparing(Employee::getName)).toList();
//		List<Employee> list2 = list.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).toList();
//		List<Employee> list3 = list.stream().filter(a->a.getSalary()>5000).toList();
//		List<Employee> list4 = list.stream().filter(a->a.getName().toLowerCase().startsWith("s")).toList();	
//		System.out.println(list1+" "+ list2+" "+ list3+" "+ list4);
				
		
		//"pending with prime,Armstrong,fibonacci, some other, partitioning and map by";

//		
//		String str = "Santosh is good boy";
//		String a[] = str.split(" ");
//		String rev = null;
//		String	stringrev= null;
//		
//		for(String str1 : a) {
//			  for(int i=str1.length(); i>=0;i--) {
//				 rev = rev+str1.charAt(i)+""; 
//					System.out.println(stringrev);
//			  }
//			   
//		}
		
//	String test = "santoshsssssaaaggghhh";
//	char[] c = test.toCharArray();
//	Map<Character, Integer> map  = new HashMap<Character, Integer>();
//	for(Character n : c) {
//	   	if(map.containsKey(n)) {
//	   		int count = map.get(n);
//	   		map.put(n, ++count);
//	   	}
//	   	else {
//	   		map.put(n, 1);
//	   	
//	   	}
//	}
//		System.out.println(map);
//     
     
     
     
    
 int number =153;
 int ss = String.valueOf(number).length();
 int sum = String.valueOf(number).chars().map(a->Character.getNumericValue(a)).map(a->(int)Math.pow(a,ss)).sum();
 
if(number==sum) {
	System.out.println("it is armstrong else no");
}
else {
	System.out.println("no");
}


int count =0;

List<Integer> list = Stream.iterate(new int[] {0,1}, a->new int[] {a[1], a[0]+a[1]}).limit(count).map(a->a[0]).toList();

   list.forEach(a->System.out.println("fibonacci check"+a));
   
   int n=3;
   
   if(n>2 && IntStream.rangeClosed(2, n).noneMatch(a->n%a==0)) {
	   System.out.println("its a prime");
   }else
	   
	   System.out.println("no");
   
   
   String str = "Madam";
   String d = str.toLowerCase();
     Boolean bt = IntStream.rangeClosed(0, d.length()/2).allMatch(a->d.charAt(a)==d.charAt(d.length()-a-1));
     System.out.println("palindrome check"+""+ bt);
     
     int t=2;
    int fact = IntStream.rangeClosed(1, t).reduce((a,b)->(a*b)).getAsInt();
    System.out.println("factorial check"+ fact);
    
  // System.out.println(list.stream().flatMap(a->a.getMobileNumber().stream()).collect(Collectors.toList()));
     
     
     
	    
	 
				 
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		Map<String, Optional<Employee>> map = list.stream().collect(Collectors.groupingBy(a->a.getDepartment(),
//				Collectors.maxBy(Comparator.comparing(a->a.getSalary()))));
//		System.out.println("highest paid in department "+ map);
//		
//		// List<Employee> list1 = list.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).toList();
//		List<Employee> list1 = list.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).toList();
//		List<Employee> list2 = list.stream().sorted(Comparator.comparing(Employee::getName)).toList();
//		System.out.println("sort by salary desc " + list1);
//		System.out.println("sort by name "+list2);
//		List<Employee> list3 =list.stream().filter(a->a.getSalary()>5000).toList();
//		System.out.println("filter salary greater than 5000 "+list3);
//		List<Employee> list4  = list.stream().filter(a->a.getName().toLowerCase().startsWith("s")).toList();
//		System.out.println("name startsWith "+list4);
	   
	}
	}


