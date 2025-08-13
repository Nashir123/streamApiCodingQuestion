package streamQuestion.api;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FilterWordOfListStartingWith {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	    String[]w= {"md","Nashir","Reza","Khan","Shahab","abdul","aadil"};
        List<String>l=Arrays.stream(w).toList();
        Map<Object, List<String>>mp=l.stream().collect(Collectors.groupingBy(x->x.charAt(0),Collectors.toList()));
        System.out.println(mp);
        
        List<Integer>list=Arrays.asList(2,5,8,9,7,6,4,1);
       List<List<Integer>>mp1= list.stream().collect(Collectors.partitioningBy(x->x%2==0,Collectors.toList())).entrySet().stream().map(x->x.getValue()).toList();
       System.out.println(mp1);
	}

}
