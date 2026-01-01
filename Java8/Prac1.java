package Java8;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Prac1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = {0,1,2,3,3,5,5,4,10,41,3,41};
		int b2[] = new int[a.length];
		int k=3;
		int count1 =0;
		for(int i=0; i<a.length;i++) {
			if(a[i]==k) {
				b2[count1]=k;
				count1++;
			}}
			for(int j=count1; j<a.length;j++) {
			 if(a[j]!=k){
               b2[j]=a[j];     
		}
}

			System.out.println(("shifting left" + Arrays.toString(b2)));
		
		int a1[] = {0,1,2,3,4};
	//	System.out.println(Arrays.toString(a)+""+Arrays.toString(a1));
		int b[] = new int[a.length];
		int j =a.length-1;
		for(int i=0;i<a.length;i++){
			b[i]=a[j];
			  j--;
		}
		System.out.println(("1)Reverse of an array"+ Arrays.toString(b)));
		Arrays.sort(a);
		System.out.println("2)Sorting of an array"+Arrays.toString(a));
     int b1[] = new int[a.length];
     Set<Integer> set = new HashSet<>();
     for(int i=0;i<a.length;i++) {
    	 set.add(a[i]);
     }
     System.out.println("3)remove duplicates"+ set);
     
   
	int c[]=IntStream.concat(Arrays.stream(a1),Arrays.stream(a)).toArray();

    System.out.println("4)print the merging of an array"+Arrays.toString(c));
    
    int max = a[0];
     for(int i=0; i<a.length;i++) {
    	 if(a[i]>max) {
    		 max=a[i];
    	 }
     }
 	Arrays.sort(a);
 	Set<Integer>set1= new HashSet<>();
 	for(int i=0;i<a.length;i++) {
 		for(int j2=i+1;j2<a.length;j2++) {
 			if(a[i]==a[j2]) {
 				System.out.println(a[i]+""+a[j2]);
 				set1.add(a[i]);
 			}
 		
 		}
 	}
 	System.out.println("5) print duplicates"+ set1);
     System.out.println("6) first highest elemment"+max);
     System.out.println("7) Any highest"+ a[((a.length)-3)]);
       
    System.out.println("Strings ---------------------------------------------------------------------------------------------------------");
    
    String str="santosh";
    
    for(int i=str.length()-1; i>=0; i--) {
    	System.out.print(str.charAt(i));
    	
    }
    
    String str1="santosh is a good boy";
    String ch[] = str.split("");
String rev="";
     for(String words:ch) {
    	 for(int i=words.length()-1; i>=0;i--) {
   rev = rev+words.charAt(i);
    	 }  
    	 rev= rev+" ";
     }
    System.out.println(" 2) Reverse of each character in an string "+ rev);
    
    String test = "testing is done";
     char ch1[] = test.toCharArray();
    Map<Character, Integer> map = new HashMap<>();
     for(Character n: ch1) {
    	 if(map.containsKey(n)){
    		 System.out.println(map.containsValue(n));
    		 int count = map.get(n);
   	 map.put(n, ++count);
   	 
    	 }
    	 else {
    		 map.put(n, 1);
    	 }
     }
    System.out.println("3) occurence of each character"+ map);
    
    List<String> lis = Arrays.asList("flower", "flintoff", "animal", "flute");
      String test1 =  lis.get(0);
      String test2 = test1.substring(0, 1);
      List<String> testing = lis.stream().filter(s->s.startsWith(test2)).collect(Collectors.toList());
      System.out.println("4) getting the list who's first two letters are true"+ testing);
      
      String alnum = "a2b3c4";
        for(int i=0; i<alnum.length();i++) {
        	if(Character.isAlphabetic(alnum.charAt(i))) {
        		System.out.print(alnum.charAt(i));
        	}else {
        		int a2 = Character.getNumericValue(alnum.charAt(i));
        		for(int i1=1;i1<a2;i1++) {
        			
        			System.out.print(alnum.charAt(i-1));
        		}
        	}
        	
        }
         String split[] = test.split("");
        StringBuilder sb1 = new StringBuilder();
        for(String spl : split) {
        sb1.append(Character.toUpperCase(spl.charAt(0))).append(spl.substring(1)).append("");
      //  sb.append(Character.toUpperCase(n.charAt(0))).append(n.substring(1)).append(" ");
       
        }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
	}

}
