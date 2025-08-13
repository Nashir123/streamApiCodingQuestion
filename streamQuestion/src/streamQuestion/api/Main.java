package streamQuestion.api;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import java.util.*;
import java.util.stream.Collectors;
public class Main {
    public static void main(String[] args) {
        List<Employee>emp = Arrays.asList(
            new Employee("Alice", "IT", 70000),
            new Employee("Bob", "HR", 60000),
            new Employee("Charlie", "IT", 80000),
            new Employee("David", "Finance", 90000),
            new Employee("Eve", "Finance", 85000)
        );
        double totalSum=emp.stream().map(x->x.getSalary()).reduce((double) 0, (a,b)->a+b);
        System.out.println(totalSum);
        List<Employee>l=emp.stream().sorted(Comparator.comparing(Employee::getSalary)).toList();
        System.out.println(l);
        double sal=emp.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).skip(1).findFirst().get().getSalary();
        System.out.println(sal);
        Map<String, List<Employee>>mp=emp.stream().collect(Collectors.groupingBy(Employee::getDepartment));
          System.out.println(mp);
          
        String s="MdNashirRezaKhan";
        String mp5=Arrays.stream(s.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).
        		entrySet().stream().filter(i->i.getValue()==1).map(x->x.getKey()).toList().getLast();
        System.out.println(mp5);
        
        List<String>word=Arrays.asList("apple","mango","apple","banana","mango","apple");
        String mx=word.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.toList())).entrySet().
        		stream().map(x->x.getValue()).sorted(Comparator.comparing(List::size)).toList().getLast().get(0);
        System.out.println(mx);
    }
}

