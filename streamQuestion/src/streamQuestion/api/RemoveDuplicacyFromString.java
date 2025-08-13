package streamQuestion.api;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class RemoveDuplicacyFromString {
	public static void main(String[] args)
	{
       String s="abcdcba";
      // System.out.println(a);
       String s1= Arrays.stream(s.split("")).distinct().collect(Collectors.joining());
       
       //System.out.println(s1);a
       String s2="My nme is md nashir reza kh";
     String s3= Arrays.stream(s2.split(" ")).sorted(Comparator.comparing(String::length).reversed()).skip(1).findFirst().get();
          System.out.println(s3);
       }

}
