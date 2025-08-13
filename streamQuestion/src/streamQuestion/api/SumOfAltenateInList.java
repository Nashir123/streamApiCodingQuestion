package streamQuestion.api;
import java.util.*;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class SumOfAltenateInList {

	public static void main(String[] args) {
      
		int[]a= {4,5,2,10,15,2,3,5,7,9,9};
		List<Integer>list=Arrays.stream(a).boxed().collect(Collectors.toList());
		//list.stream().map(i->i*i).forEach(System.out::println);
		int kth=list.stream().sorted().toList().get(3);
		System.out.println(kth);
		int x=IntStream.range(0, a.length).filter(i->i%2==0).map(i->a[i]).reduce(1,(c,b)->c*b);
	List<Integer>l1=IntStream.range(0, a.length/2).map(i->a[i]*a[a.length-1-i]).boxed().collect(Collectors.toList());
		System.out.println(l1);
		
	}

}
