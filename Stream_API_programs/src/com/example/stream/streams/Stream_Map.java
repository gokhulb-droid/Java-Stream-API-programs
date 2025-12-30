package com.example.stream.streams;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Stream_Map {
	
	public static void main(String[] args) {
		
		List<Employee> employees = new ArrayList<>();
		
		employees.add(new Employee("Gokhul",26,52000.0));
		employees.add(new Employee("Rahul",26, 86000.0));
		
		Scanner sc = new Scanner(System.in);
/*
 *		->  map() used to transform the elements
 *		-> Takes one element and convert into different form
 *		-> map() uses Function functional interface
 *			Function<T, R> {
			    R apply(T t);
			}
		-> map() returns stream only, not values.
 */
		
//		1. Multiply each number by 2
		List<Integer> value = List.of(1,2,3,4);
		value.stream().map(a -> a*2).forEach(System.out::println);
		
//		2. Square of each number
		value.stream().map(a -> a*a).forEach(System.out::println);
		
//		3. Convert Integer to Strings
		value.stream().map(String::valueOf).forEach(System.out::println);
/*
How this map(String::valueOf) here written and works?

1. What is map(string::valueOf), how it is derived?

-> see the lambda expression first,

.map( n -> String.valueOf(n)), shortcut for this using .map(String::valueOf) ( BOTH ARE SAME)

2. Step-by-step breakdown:

-> map() exactly how it works?
		-> map() takes function functional interface
		-> meaning: Input type -> output type
		-> example: Stream<Integer> --- stream<String>, in that we want Integer -> String.
	
-> String.valueOf() how it works?
		-> Accepts any type
		-> Returns String value
		
3. How Method reference(::) works?
		-> Rule: ClassName :: methodName
		-> example: className is String :: methodName is valueOf()

4. When we should use this method reference?
		-> In Lambda expression body, If only one method calls, then we can use method reference.
		-> Example: .map( n -> String.valueOf(n)) which is equals to .map(String::valueOf)
 
 * */	
			
/* Commonly used methods

1. String methods:
.map(String::toUpperCase)
.map(String::toLowerCase)
.map(String::length)

2. Wrapper class:
.map(Integer::parseInt)
.map(String::valueOf)

3. Custom class:
.map(Employee::getName)
.map(Employee::getSalary)

*/
		
		
//		4. Convert Strings into Uppercase
		List<String> names = List.of("ak","Sk","gK","ss","lenovo","AAAAbbbbbCCCCCcccDDdddd");
		System.out.println(names.stream().map(String::toUpperCase).collect(Collectors.toList()));
		
//		5. Convert Strings into Lowwercase
		System.out.println("Using lambda "+names.stream().map(a -> a.toLowerCase()).collect(Collectors.toList()));
									// or
		System.out.println("Using method reference "+names.stream().map(String::toLowerCase).collect(Collectors.toList()));
		
//		6. Get String length
		System.out.println(names.stream().map(String::length).collect(Collectors.toList()));
		
//		7. Add 10 to each number
		List<Integer> values = new ArrayList<>();
	
		System.out.println("enter n:");
		int n = sc.nextInt();sc.nextLine();
		
		for(int i=0;i<n;i++) {
			System.out.println("Enter elements: ");
			int a = sc.nextInt(); sc.nextLine();
			values.add(a);
		}
		System.out.println("Before:"+values);
		System.out.println("After:"+values.stream().map(a -> a + 10).collect(Collectors.toList()));
		
//		8. Convert List<String> into List<Integer>
		List<String> nums = List.of("10","20","30");
		System.out.println(nums.stream().map(Integer::parseInt).collect(Collectors.toList()));
		
//		9. Get the first character of each string
		// using names list ( example no.4)
		System.out.println(names.stream().map(a -> a.charAt(0)).collect(Collectors.toList()));
		
//		10. Apppend suffix to each String
		String suffix = "Learning";
		System.out.println(names.stream().map(a-> a +'_'+ suffix).collect(Collectors.toList()));
		
//		11. Convert Employee to EmployeeName
		
		List<String> empname = employees.stream().map(Employee::getName).collect(Collectors.toList());
		System.out.println("using map retrieve emp names: "+empname);
		
//		12. Convert Employee list into EmployeeAge and EmployeeSalary
		
		System.out.println("Employee Age: "+ employees.stream().map(Employee::getAge).collect(Collectors.toList()));
		System.out.println("Employee Salary: "+employees.stream().map(Employee::getSalary).collect(Collectors.toList()));

// 		13. Get only employee salary more than 60k.
		System.out.println(employees.stream().filter(x -> x.getSalary() > 60000).map(Employee::getSalary).collect(Collectors.toList()));
		
//		14. Increase salary 10%
		
		System.out.println("After 10% Salary Increment: "+employees.stream().map(e -> e.getSalary() + (e.getSalary() * 10/100)).collect(Collectors.toList()));
		
//		15. convert charArray to uppercase characters.
		
		List<Character> chars = List.of('a','b','c');
		System.out.println(chars.stream().map(Character::toUpperCase).collect(Collectors.toList()));
		
//		16. Convert String → reversed string( im taking employee names and reverse it)
		System.out.println("String normal oder: "+
				employees
				.stream()
				.map(Employee::getName)
				.sorted()
				.collect(Collectors.toList())
				);
		
//		17. using StringBuilder inside .map() to reverse the string letters
		System.out.println("String -> reversed String: "+ 
				employees
				.stream().
				map(r -> new StringBuilder( r.getName()).reverse().toString())
				.collect(Collectors.toList())
				);
		
//		18. using sorted() method in stream, by using Collections.reverseorder() we can reverse the order of String
		System.out.println("String order Reverse:"+employees.stream().map(Employee::getName)
				.sorted(Collections.reverseOrder())
				.collect(Collectors.toList())
				);
		
// 		19. using comparator to reverse the order
		System.out.println("String Order Reverse using comparator: "+employees
				.stream()
				.sorted(Comparator.comparing(Employee::getName).reversed())
				.map(Employee::getName)
				.collect(Collectors.toList())
				);
		
//		20. Both String reversal + reverse order of String
		System.out.println("both Order reverse + String reverse: "+ 
				employees
				.stream()
				.sorted(Comparator.comparing(Employee::getName).reversed())
				.map( e-> new StringBuilder(e.getName()).reverse().toString())
				.collect(Collectors.toList())
				);
	
		sc.close();
	}
}
