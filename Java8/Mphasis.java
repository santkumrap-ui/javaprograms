package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Mphasis {

	public static void main(String[] args) {
		List<String> str = Arrays.asList("flower", "flag","kumar");
		  
		   String str1 = str.get(0);
		   String str2 = str1.substring(0,2);
		   System.out.println(str1);
		   System.out.println(str2);
		   str.stream().filter(a->a.startsWith(str2)).collect(Collectors.toList()).forEach(a->System.out.println(a));

	}

}
