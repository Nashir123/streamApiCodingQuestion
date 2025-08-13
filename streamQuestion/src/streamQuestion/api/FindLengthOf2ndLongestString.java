package streamQuestion.api;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindLengthOf2ndLongestString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
                String s="My Name is Md NashirReza Khan shahab hai Md Name";
                String []a=s.split(" ");
           String s1=     Arrays.stream(a).sorted(Comparator.comparing(String::length).reversed()).skip(1).findFirst().get();
           System.out.println(s1);
           
           //find string with its count
//         Map<String,Long>mp = Arrays.stream(a).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));;
//         System.out.println(mp);
         
       
          
	}

}
