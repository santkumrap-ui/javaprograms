package Java8;

import java.util.Arrays;
import java.util.Collections;
import java.util.stream.IntStream;


public class Arrays1 {

	public static void main(String[] args) {
		int a[] = {1,2,7,8,3,4,5};
		int b[] = {2,3,4,5,6,10,20,30};
		int a1[] = new int[10];
		int b1[] = new int[10];
		int k=0;
   int j[] = {20,9,8,7,10,11};
   Arrays.sort(j);
   for(int o=0; o<j.length; o++) {
   System.out.println(j[o]);
   }
  
   //Arrays.sort(a);
  Arrays.sort(j);
int[] desc = IntStream.of(j).boxed().sorted(Collections.reverseOrder()).mapToInt(Integer::intValue).toArray();


int []des =IntStream.of(j).boxed().sorted(Collections.reverseOrder()).mapToInt(Integer::intValue).toArray();
for(int o=0; o<desc.length; o++) {
	   System.out.println(desc[o]);
	 //  System.out.println("descending order");
	   }
		
		for(int i=a.length-1; i>=0; i--) {
		if(k!=7) {
			a[k]=a[i];
		//	System.out.print(a[k]+" "+a[i]);
		//	System.out.println();
			k++;
		}
			//System.out.print(k+" ");
		}
	
	//	System.out.println();
		
		for(int i=0; i<a.length;i++) {
		System.out.print(a[i]+" ");
			
		}
		

	}

}

/*Notes:
	
	Arrays.sort - only ascending 
	Collection.reverseOrder()->works only with objects(wrapper) not with primitive data
	so java forces boxing->sorting->unboxing
	IntStream.of(arr)-> converts primitive array to an intstream
	still working with primitives,not objects
	int[] arr ={1,2,3};
	1->2->3
	
	boxed-> converts each primitive int into an integer, as Collection.reverseorder works only for objects
	sorted(Collection.reverseOrder) internally uses comparator
	.mapToInt(Integer::intValue) converts back to primitive int
	unboxing
	integer(9)-> int(9)
	to Array-> collects the intStream to new int[]array
	
	boxing->sorting-unboxing and converts to array
	
	*/














