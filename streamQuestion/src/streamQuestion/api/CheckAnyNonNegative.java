package streamQuestion.api;
import java.util.*;
import java.util.Arrays;

import javax.security.auth.x500.X500Principal;

public class CheckAnyNonNegative {

	public static void main(String[] args) {
          List<Integer>list=Arrays.asList(5,1,3,5,6);
          
          boolean b=list.stream().allMatch(n->n>0);
          System.out.println(b);
          
          //product of all element
          
          int p=list.stream().reduce(1,(a,c)->a*c);
          System.out.println(p);
          
		
	}

}
