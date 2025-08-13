package streamQuestion.api;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FindAnagram {

	public static void main(String[] args) {
          
		String[] a= {"tea","eat","reza","zare","kam","mak","tree"};
		List<String>list=Arrays.stream(a).toList();
		System.out.println(list);
		
	Map<Object, List<String>>mp=list.stream().collect(Collectors.groupingBy(x->Arrays.stream(x.split("")).sorted().toList()));
		 System.out.println(mp);
	}

}
