package streamQuestion.api;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.*;
public class CountEachWordPresent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
               String s="My Name is Md Nashir Reza Khan My Name is Khan shahab";
               Map<String, Long>mp=Arrays.stream(s.split(" ")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
               System.out.println(mp);
               //find length of longest word
               String[]a=s.split(" ");
               List<String>arr=Arrays.stream(a).toList();
               int n=arr.stream().max(Comparator.comparing(String::length)).get().length();
               //2nd way
               int m=  arr.stream().sorted(Comparator.comparing(String::length).reversed()).findFirst().get().length();
               System.out.println("first way n= "+n+" 2nd way m= "+m);
               
               //String have 2nd highest length
               String s1=arr.stream().sorted(Comparator.comparing(String::length).reversed()).skip(1).findFirst().get();
               System.out.println(s1);
	}

}
