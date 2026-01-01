package Java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Revstr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   String str= "santosh is good boy";
     String rev = "";
     String str1[] = str.split(" ");
     System.out.print(Arrays.toString(str1));
     for(String n :str1) {	
    	 for(int i = n.length(); i>0; i--) {
    		 rev = rev+n.charAt(i-1)+"";		
    		 }	 
     }
     System.out.println(rev);
    	System.out.println("can done with rev,palindrome, reverse with wordsstartsWith, make first letter as caps, count of character "
    			+ "first non repeated, most repeated without streams,count,alphabet and digit, both are anagram");	 
    	
      List<String> list = Arrays.asList("flower", "flag", "flintoff", "cameraman");
      String str4 = list.get(0);
          String str5 = str4.substring(0,2);
          list.stream().filter(a->a.startsWith(str5)).collect(Collectors.toList()).forEach(a->System.out.println(a));
          
          String test = "saaaaantosh";
          StringBuilder sb = new StringBuilder();
          for(String n : str1) {
        sb.append(Character.toUpperCase(n.charAt(0))).append(n.substring(1)).append(" ");
          }
        System.out.println(sb);
        System.out.println(Stream.of(str.split(" ")).map(a-> new StringBuilder().append(a).reverse()).collect(Collectors.joining(" ")));
         
        Map<Character, Long> map = test.chars().mapToObj(a-> Character.toLowerCase((char) a)).collect(Collectors.
        		groupingBy(Function.identity(),LinkedHashMap:: new, Collectors.counting()));
        System.out.println(map);
        char ch = test.chars().mapToObj(a-> Character.toLowerCase((char) a)).collect(Collectors.
        		groupingBy(Function.identity(),LinkedHashMap:: new, Collectors.counting())).entrySet().stream().
                     filter(a->a.getValue()>1).map(a->a.getKey()).findFirst().get();
        		   System.out.println(ch);
        		 //  without using string methods
         char[] ch1 = test.toCharArray();
         System.out.println(Arrays.toString(ch1));
         char ch2 =' ';
         int k1=0;
         Map<Character, Integer> map1 = new HashMap<>();
         for(Character n: ch1) {
        	 if(map1.containsKey(n)){
        	int count = map1.get(n);
        		 map1.put(n, ++count);
        		 if(count>k1) {
        			 k1=count;
        			 ch2=n;
        		 }
        	 }else {
        		 map1.put(n, 1);    		 
        	 }
         }
         System.out.println(map1);
         System.out.println(ch2+" "+k1);
        String alpha = "a2b3c4d5";
        for(int i=0; i<alpha.length();i++) {
        	if(Character.isAlphabetic(alpha.charAt(i))) {
        	System.out.print(alpha.charAt(i));
        	}else {
        		int a4 = Character.getNumericValue(alpha.charAt(i));
        		
        		for(int j=0;j<a4; j++) {
        			System.out.print(alpha.charAt(i-1));
      		}   		
        	}  	
        	}
        System.out.println("");
        
        String ss = "listen";
        String ss1 = "pilent";
         
        if(ss.length()== ss1.length()) {
        	char[] ct = ss.replaceAll("\s","").toCharArray();
        	char[] ct1 = ss1.replaceAll("\s","").toCharArray();  
        	Arrays.sort(ct);
        	Arrays.sort(ct1);
        	if(Arrays.equals(ct, ct1)) {
        		System.out.println("both are anagram");   		
        	}else
        		System.out.println("both are not anagram");   	
        }
        
        
	}

}
