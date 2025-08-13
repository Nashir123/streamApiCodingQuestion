package streamQuestion.api;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.*;
public class FindStringHavingOnlyNumericChar {

	public static void main(String[] args) {
       
		String[]a= {"abc","def","ghi","123","456"};
		List<String>list=Arrays.stream(a).collect(Collectors.toList());
		List<String>list1=	list.stream().filter(x->x.matches("[0-9]+")).collect(Collectors.toList());
		System.out.println(list1);
	}

}
