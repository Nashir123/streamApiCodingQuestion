package streamQuestion.api;
import java.lang.reflect.Array;
import java.util.*;
public class LengthOfLongestString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="my name is md NashirReza Khan shahab";
		String[]a=s.split(" ");
		int[]b= {2,8,0,1,5,6,4};
		
		//boxed() usees for convert stream to integer
	int l=Arrays.stream(b).boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
	
	   //print string which have  highest length
	  String s1=Arrays.stream(a).max(Comparator.comparing(String::length)).get();
             System.out.println(s1);
             
        //Find second highest length of word 
             
        String s2=  Arrays.stream(a).sorted(Comparator.comparing(String::length).reversed()).skip(1).findFirst().get();   
        System.out.println("2nd highest length : "+s2);
	}

}
