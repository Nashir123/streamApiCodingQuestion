package streamQuestion.api;

import java.util.List;
import java.util.stream.Collectors;

public class DivideListIntoTwoListBasedOnEvenAndOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
            List<Integer>list=List.of(1,2,3,4,5,6,7,8,9,10);     
            
            List<List<Integer>>newList=list.stream().collect(Collectors.partitioningBy(x->x%2==0,Collectors.toList())).entrySet().
            		stream().map(x->x.getValue()).collect(Collectors.toList());
            System.out.println(newList);
	}

	

}
