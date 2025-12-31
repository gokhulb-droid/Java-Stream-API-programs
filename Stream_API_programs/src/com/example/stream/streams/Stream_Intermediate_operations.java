package com.example.stream.streams;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Stream_Intermediate_operations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		List<Employee> employees = new ArrayList<>();
		
		employees.add(new Employee("Gokhul",26,52000.0));
		employees.add(new Employee("Rahul",26, 86000.0));
		employees.add(new Employee("Vikram", 32, 125000.0));

		/*
		 * Intermediate operations in Stream API
		 * distinct(), skip(), limit(), peek(), sort(), customSort
		 * mapToInt(), mapToLong(), mapToDouble()
		 */

//		1. Distinct() -> it avoids duplicate elements, gives unique elements
		System.out.println("Distinct() operation");
		System.out.println(List.of(1,2,2,3,3,4,4,5).stream().distinct().collect(Collectors.toList()));
		
//		count distinct elements
		
		System.out.println("count: "+List.of(1,2,2,3,3,4).stream().distinct().count());
		
		// Distinct characters
		String s = "JavaSpringApplication";
		s.chars().distinct().forEach(c -> System.out.print((char)c));
//		Note: chars() - an IntStream of char values from this sequence
		
		
//		2. limit() - Limit the number of elements. it returns n number of elements from 0 to n.
		System.out.println("\n Limit() operation");
		List<Integer> list = List.of(1,2,3,4,5,6,7,8,9);
		
		System.out.println(list.stream().limit(1).collect(Collectors.toList())); // [1]
		System.out.println(list.stream().limit(4).collect(Collectors.toList())); // [1, 2, 3, 4]
		System.out.println(list.stream().limit(6).collect(Collectors.toList())); // [1, 2, 3, 4, 5, 6]
		
		// Top 4 values from the list.
		System.out.println( list.stream()
				.sorted(Collections.reverseOrder())
				.limit(4)
				.collect(Collectors.toList())
				);

	//	 Limit long stream
		IntStream.range(1,100).limit(5).forEach(System.out::println);
		
//		3.  skip() - Skip first n elements and returns the remaining elements.
		System.out.println("Skip() operation");
		// skip first 2 elements
		System.out.println(list.stream().skip(2).toList()); //[3, 4, 5, 6, 7, 8, 9]

		// skip the first 2  even elements.
		System.out.println( list
				.stream()
				.filter(x-> x%2==0)
				.skip(2)
				.toList()
				); //output: [6, 8]
		
		// skip the first 3 odd elements
		
		System.out.println(
				list.stream()
				.filter( x -> x%2 !=0)
				.skip(3)
				.toList()
				); // [7, 9]
		
//		4. sorted()
		System.out.println("sorted() operation");
		
		// sort numbers
		System.out.println( List.of(3,1,2,6,6,4,5).stream().distinct().sorted().collect(Collectors.toList()));
		
		// sort the characters
		System.out.println(List.of("V","Z","A","S","N").stream().sorted().collect(Collectors.toList()));
		
		// Reverse the numbers
		System.out.println(List.of(3,1,2,6,6,4,5)
				.stream()
				.distinct()
				.sorted(Comparator.reverseOrder())
				.collect(Collectors.toList())
				);
		
/*

	when to use Comparator.reverseOrder() vs Comparator.Comparing()
	
	=> Comparator.reverseorder():
		-> You are sorting simple Comparable types
		->Types already implement Comparable
		->Examples: Integer, String, Double, LocalDate
		-> NOT for custom objects directly

		❌ WRONG Usage
			employees.stream()
			    .sorted(Comparator.reverseOrder()); // ❌ Compile-time error
			📌 Reason: Employee does NOT implement Comparable

	=> Comparator.Comparaing()
		-> Sorting only CUSTOM objects
		-> Sorting based on one field
		-> Sorting using getter methods
		
		Example: sort by employeeName, sort by employeeSalary
		
		// Ascending order
		employees.stream().sorted(Comparator.comparing(Employee::getEmployeeName).toList();
		employees.stream().sorted(Comparator.comparing(Employee::getEmployeeSalary).toList();
		
		//Descending order
		 employees.stream().sorted(Comparator.comparing(Employee::getEmployeeName).reversed()).toList();
		 employees.stream().sorted(Comparator.comparing(Employee::getEmployeeSalary).reversed()).toList();
 * 		
 */
		// Ascending
		System.out.println(
				employees.
				stream()
				.sorted(Comparator.comparing(Employee::getSalary))
				.map(Employee::getSalary)
				.collect(Collectors.toList()));
		//Descending
		System.out.println(
				employees.
				stream()
				.sorted(Comparator.comparing(Employee::getSalary).reversed())
				.map(Employee::getSalary)
				.collect(Collectors.toList()));
		
		//5. mapToInt() = converts stream elements into int, returns IntStream and type 'int'
		
		System.out.println("mapToInt()");
		System.out.println(List.of("a","bb").stream().mapToInt(String::length).sum());
		
		
		// mapToDouble() = = converts stream elements into double, returns DoubleStream and type 'double'
		System.out.println("mapToDouble()");
		System.out.println(employees.stream().mapToDouble(Employee::getSalary).sum());
		System.out.println(employees.stream().mapToDouble(Employee::getSalary).max());
		System.out.println(employees.stream().mapToDouble(Employee::getSalary).min());
		System.out.println(employees.stream().mapToDouble(Employee::getSalary).average());
	}

}
