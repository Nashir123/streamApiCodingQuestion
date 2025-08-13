package streamQuestion.api;
import java.util.*;
import java.util.Arrays;
import java.util.stream.Stream;

public class MergeTwoListIntoSingle {

	public static void main(String[] args) {

		List<Integer>l1=Arrays.asList(1,5,4,6,7,8);
		List<Integer>l2=Arrays.asList(4,3,2,10,12,-9);
		List<Integer>list=Stream.concat(l1.stream(), l2.stream()).toList();
		System.out.println(list);
	}

}
