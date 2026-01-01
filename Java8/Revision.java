package Java8;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.IntStream;

public class Revision {

	// Note : Sorting, first, nth highest, concat/merge, remove duplicates, print duplicates, reverse an array, left shift/right shift, smallest positive
	public static void main(String[] args) {
		int a[]=new int[10];
	
		a[0]=1;
		a[1]=2;
		a[2]=3;
		int a1[] = {1,2,3,4,18,6};
		
		int b[] = {1,2,3,4,5,6,7,8,7,7};
		int c[]=IntStream.concat(Arrays.stream(a1),Arrays.stream(b)).toArray();
		int max=a1[0];
		for(int i=0;i<a1.length;i++) {
			  if(a1[i]>max) {
				  max=a1[i];			
			  }
		}
		Set<Integer> set = new HashSet<Integer>();
		for(int i=0;i<b.length;i++) {
			for(int j=i+1; j<b.length;j++) {
				if(b[i]!=b[j]) {
					set.add(b[i]);
				}
			}
		}
		int d[]= new int[b.length];
		int k=0;
		System.out.println("to find the length of an array "+ b.length);
		for(int i=b.length;i>0;i--) {
	
			d[k] = b[i-1];
			k++;
			
		}
	    System.out.println("Reverse of an array "+ Arrays.toString(d));
		System.out.println("merging of two arrays "+ Arrays.toString(c));
		System.out.println("Remove duplicates in an arrayset "+set);
		System.out.println("printing the first highest " + max);
		Arrays.sort(a1);
		System.out.println("printing any highest " + a1[((a1.length)-1)]);
		
	
	}

}
