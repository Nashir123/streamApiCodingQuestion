package streamQuestion.api;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
public class StartingWithSpecfic {

	public static void main(String[] args) {
          
		  List<Integer> myList = Arrays.asList(10,15,8,49,25,98,32,32,10,15,49);
		  List<Integer>l= myList.stream().map(x->String.valueOf(x)).filter(x->x.charAt(0)=='1').map(x->Integer.parseInt(x)).toList();
		  System.out.println(l);
		  
		  //find duplicate
		  List<Integer>l1=myList.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream()
				  .filter(x->x.getValue()>1).map(x->x.getKey()).toList();
		  System.out.println(l1);
		  
		  List<String> names = Arrays.asList("AA", "BB", "AA", "CC");
		  List<String>ans=names.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet()
				  .stream().filter(x->x.getValue()>1).map(x->x.getKey()).toList();
		  System.out.println(ans);
				  
		 }

}
