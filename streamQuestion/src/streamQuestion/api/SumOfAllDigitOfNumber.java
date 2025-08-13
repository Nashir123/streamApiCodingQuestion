package streamQuestion.api;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class SumOfAllDigitOfNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
           int n=1234568;
           
           int s=Arrays.stream(String.valueOf(n).split("")).map(x->Integer.parseInt(x)).reduce(0,(a,b)->a+b);
           System.out.println(s);
           
           //find elememt in list  which have more tham one  
           
           List<Integer>list=Arrays.asList(1,2,2,1,3,4,5,6,6,7,7,7,7,0);
           
           List<Integer>l=list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
        		   .entrySet().stream().filter(i->i.getValue()>1).map(x->x.getKey()).toList();
           System.out.println(l);
           
           //check pelindrom of string
           String str="abcdedcbaf";
           
           boolean b=IntStream.range(0, str.length()/2).allMatch(i->str.charAt(i)==str.charAt(str.length()-1-i));
           System.out.println(b);
	}

}
