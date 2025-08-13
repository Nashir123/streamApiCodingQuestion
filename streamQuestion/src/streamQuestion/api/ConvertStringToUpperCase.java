package streamQuestion.api;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ConvertStringToUpperCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         String[]w= {"md","Nashir","Reza","Khan","Shahab"};
         List<String>l=Arrays.stream(w).toList();
         List<String>list=l.stream().map(x->x.toUpperCase()).toList();
         System.out.println(list);
         int[]a= {2,4,6,8,20,0,50};
          List<Integer>ls= Arrays.stream(a).boxed().toList();
          int mx=ls.stream().sorted().findFirst().get();
          System.out.println(mx);
         
	}

}
