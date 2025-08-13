package streamQuestion.api;

import java.util.Arrays;
import java.util.stream.Collectors;

public class FindProductTwoIntegerInList {

	public static void main(String[] args) {
       int[]a= {15,5,6,7,8,9,10,11};
       
       //reduce(starting value ,lambdaExpe)
     int  x=  Arrays.stream(a).boxed().collect(Collectors.toList()).stream().limit(3).reduce(1,(c,b)->c*b);
     // 1*a*b;
     //if starting value 2 hota 2*a*b answer hoga
       System.out.println(x);
	}

}
