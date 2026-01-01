package Java8;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.IntStream;

public class Practice {

	public static void main(String[] args) {
		int a[] = {1,2,3,4,5,6,7,8,9,10};
		int b[] = {1,2,3,6};
		
		int h = a[0];
		
	for(int i=0; i<a.length;i++) {
//		System.out.println(a[i]);
		if(a[i]>h) {
		h=a[i];
		}
	}
		
	Set<Integer> set = new HashSet<Integer>();
	for(int i=0;i<a.length;i++) {
		for(int j=i+1; j<a.length; j++) {
			if(a[i]!=a[i+1]) {
				set.add(a[i]);
			}
		}
	}
   //  Arrays.sort(a);
     Arrays.sort(a);
     
     //System.out.println(a[((a.length)-1)-1]);
	//	System.out.println(set);
     
     int a1[] = {1,2,3,4,5};
     int b1[]= {2,3,4,5};
     
     //int c1 []= new int[a.length+b1.length];
     
    int c1[]= IntStream.concat(Arrays.stream(a), Arrays.stream(b1)).toArray();
     
     //System.out.println("Merged Array= "+ Arrays.toString(c1));
      
     
     int cg1[]= IntStream.concat(Arrays.stream(a1), Arrays.stream(c1)).toArray();
     
//     for(int i=1;i<=4;i++) {
//    	
//    	for(int j=4; j>=i; j--) {
//    	// for(int j=1; j<=i; j++) {
//    	 System.out.print("*");
//    	
//     }System.out.println("");
//    	 
     int n=5;
//     for(int i=1;i<=n;i++) {
//    	 for(int j=1;j<=i;j++)
//    		 System.out.print("* ");
//    	 System.out.println("");
//     }
//     for(int i=1;i<=4;i++) {
//    	 for(int j=4;j>=i;j--)
//    		 System.out.print("* ");
//    	 System.out.println("");
//     }
//     System.out.println("");
     
     for(int i=1;i<=n;i++) {
    	 for(int j=n-1;j>=i;j--)
    		 System.out.print(" ");
    	 for(int k=1;k<=i;k++)
    		 System.out.print("*");
    	 
    		  
    	 for(int j=1;j<i;j++)
		 System.out.print("*");
	 System.out.println("");
     }
	}
	
}


