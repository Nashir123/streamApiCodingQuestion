package streamQuestion.api;

import java.util.Arrays;

public class FindStringHaveSpecficVowel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          String s="My Name is Md Nashir reza living in sitamarhi distict village marpa post pipradadadn";
          Arrays.stream(s.split(" ")).filter(word->word.chars().filter(ch ->"aeiouAEIOU".indexOf(ch)!=-1).count()==2).forEach(System.out::println);
          
          System.out.println("");
          
          //Note another way using regix 
          
          Arrays.stream(s.split(" ")).filter(word->word.replaceAll("[^aeiouAEIUO]", "").length()==2).forEach(System.out::println);
          
	}

}
