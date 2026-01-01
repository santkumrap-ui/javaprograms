package Java8;

import java.util.HashMap;
import java.util.Map;

public class Arraysandstrings {

	public static void main(String[] args) {
	
//		String s4 = "a2b3c4";
//		char[] ch = s4.toCharArray();
//		for(int i=0;i<ch.length;i++) {
//			if(Character.isDigit(i)) {
//				
//				System.out.println(i);
//			}
//			
//		}
//      
		
		String str = "a12b3c4d4";
		 char ch[] = str.toCharArray();
		 for(int i=0; i<ch.length; i++) {
		
			 if(Character.isDigit(ch[i])) {
				 char c =ch[i-1];
				 int k=0;
				 while(i<ch.length && Character.isDigit(ch[i])) {
					 k =k*10+(ch[i]-'0');
					 i++;
					 
				// System.out.print("print k value : " + k);
					 // Character.isNumeric(ch[i]);
				// System.out.println();
					 }
				 for(int j=0; j<k;j++) {	
					 
					 System.out.print(c+" ");
					 
				 }
			 }
			 
		 }

      }
       
            
        
	                 }

/*notes:  
 * the if condition detects the beginning of a numeric sequence while will check all continous or consecutive digits character to form a multidigit number
 * if - starts check
 * while continuation check.
 */
	



