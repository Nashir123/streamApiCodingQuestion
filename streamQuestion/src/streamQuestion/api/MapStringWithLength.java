package streamQuestion.api;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MapStringWithLength {

	public static void main(String[] args) {

	          String[]w= {"md","Nashir","Reza","Khan","Shahab"};
	         List<String>l=Arrays.stream(w).toList();
	         List<String>list=l.stream().map(x->x.toUpperCase()).toList();
	         
	         Map<Integer, List<String>>mp=list.stream().collect(Collectors.groupingBy(x->x.length(),Collectors.toList()));
	         System.out.println(mp);
	}

}
