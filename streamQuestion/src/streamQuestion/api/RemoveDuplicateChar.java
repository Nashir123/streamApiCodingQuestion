package streamQuestion.api;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class RemoveDuplicateChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="abcdacdeefeg";
		//Two ways one direct convert string into array of string then find use distinct().forEach(System.out::print)
		  Arrays.stream(s.split("")).distinct().forEach(System.out::print);
		  
		  System.out.println();
		
		  //2nd Method convert this array Of stream to String 
	   String s1=   Arrays.stream(s.split("")).distinct().collect(Collectors.joining());
	   System.out.println(s1);

	}

}
