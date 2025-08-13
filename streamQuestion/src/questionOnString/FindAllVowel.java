package questionOnString;
import java.util.*;
import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;

public class FindAllVowel {

	public static void main(String[] args) {

		   String s="Md123 Nashir@123 Reza Khan Shahab456 University Makaut";
		   System.out.println(s.length());
		   String s1=s.toLowerCase();
		   System.out.println(s1);
		   long c=Arrays.stream(s.split("")).filter(ch->"aeiou".indexOf(ch)!=-1).count();
		   System.out.println(c);
		   //?=.*\d)
		   String str=Arrays.stream(s.split(" ")).sorted(Comparator.comparing(String::length).reversed()).skip(1).findFirst().get();
		   System.out.println(str);
		  // List<String>list=Arrays.stream(s.split(" ")).filter(x->x.matches("?=.[0-9]?=.")).toList();
		   //System.out.println(list);
		
		   
		   //sorted with length
		   List<String>list=Arrays.stream(s.split(" ")).sorted(Comparator.comparing(String::length)).toList();
		   System.out.println(list);
		   
		   //reversed list of word ie total list 
		   List<String>list2=Arrays.stream(s.split(" ")).toList().reversed();
		   
		   //reverse each word from List Of String
		   //iterate Each String split String into Array of char then reverse then
		   //joining all char into string
		   List<String>list1=Arrays.stream(s.split(" ")).map(x->Arrays.stream(x.split("")).toList().reversed().stream().collect(Collectors.joining())).toList();
		   System.out.println(list1);
	}

}
