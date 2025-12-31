package com.example.stream.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Stream_Terminal_operations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> employees = new ArrayList<>();
		
		employees.add(new Employee("Gokhul",26,52000.0));
		employees.add(new Employee("Rahul",26, 86000.0));
		employees.add(new Employee("Vikram", 32, 125000.0));
/*
	Terminal operations are used to end the stream process and triggers the execution of all intermediate operations
	
	Does not return stream, cannot be reused after terminal operation
	
	-> Classification of Terminal Operations
		1️. Reduction Operations - Return a single value
			 * forEach() - used for iteration
			 * reduce() - combines elements into one
			 * count() - returns number of elements
			 * sum() - primitive streams
			 * average() - optional result 
				 why? bcz it may gives null value or zero value to avoid this optional is used.
			 * min()/max() - optional result
		
		2️. Collection Operations - Return collection/map
		
			* Collect() - 
				Common Collectors
					Collectors.toSet()
					Collectors.toMap()
					Collectors.groupingBy()
					Collectors.partitioningBy()
					Collectors.counting()
					Collectors.summingDouble()
					Collectors.mapping()
		
		3️. Matching & Finding Operations - Return boolean / Optional
			* anyMatch() - boolean result
			* allMatch() - boolean result
			* noneMatch() - boolean result
			* findFirst() -- single stream, optional result
			* findAny()  -- it uses PARALLEL STREAMS, optional result
 */

		// reduce()
		List<Integer> sum = List.of(1,2,3);
		System.out.println(sum.stream().reduce(0, Integer::sum));
		
		double sal = employees.stream().map(Employee::getSalary).reduce(0.0, Double::sum);
		System.out.println(sal);
		
		// count()
		
		long count = employees.stream().count();
		System.out.println(count);
		
		// findFirst()
		Optional<String> first = employees.stream().map(Employee::getName).findFirst();
		System.out.println(first);
		
		//findAny()
		Optional<String> any = employees.parallelStream().map(Employee::getName).findAny();
		System.out.println(any);
	}

}
